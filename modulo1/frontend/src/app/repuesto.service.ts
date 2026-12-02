import { inject, Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Repuesto } from './repuesto';

@Injectable({providedIn: 'root'})//indica q puede ser inyectado
export class RepuestoService{


  //Sirve para conectar con el backend mediante peticiones http:get,post
  private readonly http = inject(HttpClient)

  //variable que guarda la direccion de la api
  private readonly apiUrl = 'http://localhost:8080/api/repuestos';

  //metodo para obtener la lista de  repuestos
  listar(): Observable<Repuesto[]> {
    return this.http.get<Repuesto[]>(this.apiUrl);
  }




}
