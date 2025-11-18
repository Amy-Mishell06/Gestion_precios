Tema:
Gestión de precios de casas y departamentos usando colecciones en Java.
Objetivo:
1.	Estructura de Datos
•	Utilice un ArrayList<Double> para almacenar los precios ingresados por el usuario.
2.	Menú Principal
El sistema debe presentar un menú en consola con las siguientes opciones:
===== MENÚ DE PRECIOS INMOBILIARIOS =====
1.	Ingresar precio
2.	Mostrar todos los precios
3.	Mostrar precio más alto
4.	Mostrar precio más bajo
5.	Mostrar precio iguales
6.	Buscar un precio específico
7.	Salir
Seleccione una opción:
<img width="472" height="286" alt="image" src="https://github.com/user-attachments/assets/41d987f3-2065-4c65-af23-bfbd780e0ff4" />
3.	Funcionalidades a implementar

Opción 1: Ingresar precio
•	Solicitar al usuario un valor numérico (double).
•	Agregar el valor al ArrayList.
•	Validar que sea un número mayor que cero.
<img width="459" height="338" alt="image" src="https://github.com/user-attachments/assets/4ce06abc-217d-42ec-a6fb-40174abbab36" />
<img width="399" height="559" alt="image" src="https://github.com/user-attachments/assets/7615cc5b-8da4-47bd-aab4-4fddcd58b138" />
Opción 2: Mostrar todos los precios
•	Mostrar cada precio almacenado.
•	Si no hay precios, mostrar el mensaje: "No existen precios registrados."
<img width="491" height="339" alt="image" src="https://github.com/user-attachments/assets/7263e7d4-a87b-4381-a970-975e3b7a6318" />
<img width="469" height="340" alt="image" src="https://github.com/user-attachments/assets/fbdf472c-84d1-496a-b3f4-a798376e665d" />
Opción 3: Mostrar el precio más alto
•	Recorrer el ArrayList para obtener el valor máximo.
•	Mostrar el resultado.
<img width="520" height="336" alt="image" src="https://github.com/user-attachments/assets/1d9f0b9c-e14a-4632-ba7b-57f007df56e6" />
Opción 4: Mostrar el precio más bajo
•	Recorrer el ArrayList para obtener el valor mínimo.
•	Mostrar el resultado.
<img width="526" height="331" alt="image" src="https://github.com/user-attachments/assets/9b04280b-aaf7-4741-98e8-2748bfecdcf4" />
Opción 5: Mostrar el precio iguales
•	Recorrer el ArrayList para obtener el valor igual.
•	Mostrar el resultado.
<img width="613" height="342" alt="image" src="https://github.com/user-attachments/assets/3e5aac57-018a-4d84-bfc7-15637f299ebc" />
Opción 6: Buscar un precio
•	Pedir un precio al usuario.
•	Verificar si ese precio existe en el ArrayList usando contains.
•	Mostrar un mensaje indicando si se encontró o no.
<img width="630" height="417" alt="image" src="https://github.com/user-attachments/assets/2b96cd49-66ad-49fc-ab22-1005a796d4fc" />
Opción 7: Salir
•	Finaliza el programa.
<img width="531" height="405" alt="image" src="https://github.com/user-attachments/assets/ba851202-fa45-439f-af53-f5e9e79dec51" />
Indicaciones
1.	Crear una clase principal llamada GestionPrecios.
2.	Declarar un ArrayList<Double> para almacenar los precios.
3.	Implementar un menú repetitivo usando while o do-while.
4.	Usar Scanner para ingresar datos.
5.	Validar que los precios ingresados sean positivos.
6.	Utilizar métodos para organizar mejor el código (opcional):
o	ingresarPrecio()
o	mostrarPrecios()
o	precioMasAlto()
o	precioMasBajo()
o	precioIguales()
o	buscarPrecio()
7.	Probar el programa ingresando al menos 5 precios distintos.
<img width="436" height="471" alt="image" src="https://github.com/user-attachments/assets/b9ed1958-320c-40ee-8f5b-0076fb34ad29" />
