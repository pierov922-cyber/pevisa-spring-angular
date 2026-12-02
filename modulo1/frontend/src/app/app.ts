import { Component, inject, signal } from '@angular/core';
import { Repuesto } from './repuesto';
import { RepuestoService } from './repuesto.service';

@Component({
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})

export class App {//permito q esta clase pueda utilizarse desde otros archivos

  private readonly  repuestoService = inject(RepuestoService)//otengo el servicio

  protected readonly repuestos = signal<Repuesto[]>([]);

  protected readonly cargando = signal(true);

  protected readonly error = signal<string | null>(null);

  constructor() { //se ejecuta cuando se crea el componente
    //pido al backend q envie los repuestos   .sucribe se queda esperando la respuesta
      this.repuestoService.listar().subscribe({
        next: (repuestos)=> {
          this.repuestos.set(repuestos),//guardo la lista en el signal para poder usarlo
          this.cargando.set(false) 
        },
        error: (err) => {
          this.error.set("error al cargar los repuestos: " ),
          this.cargando.set(false)
        }
      });

  }


}
