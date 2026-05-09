Proyecto Fin de curso
GaliturEva


Manual de usuario

Base de datos: excursiones
usuario: root
contraseña: abc123.                                             

Para instalar el componente: 
Instrucciones para ejecutar el proyecto reservasExcursiones con el componente tiempoDescuento


Este proyecto está dividido en dos módulos independientes:

Componente personalizado: tiempoDescuento
(Paquete reutilizable en formato .jar que se utiliza en la aplicación principal)                                                                                                                                                

Aplicación principal: reservasExcursiones
(Aplicación orientada al cliente final para reservar excursiones)

🛠️ Opción recomendada: Usando Maven
 Instrucciones para instalar el componente tiempoDescuento en el repositorio local de Maven
Para utilizar el componente tiempoDescuento en tu proyecto de Maven, sigue estos pasos:

1. Descarga el archivo .jar
Primero, recibe el archivo tiempoDescuento-1.0-SNAPSHOT.jar que te he proporcionado.

2. Coloca el archivo .jar en tu máquina
Guarda el archivo .jar en una carpeta en tu computadora. Por ejemplo, puedes guardarlo en C:\Usuarios\Profesor\tiempoDescuento\.

3. Ejecuta el comando Maven para instalar el archivo .jar en tu repositorio local
Abre una terminal (CMD o PowerShell) y ejecuta el siguiente comando, ajustando la ruta del archivo .jar a la ubicación donde lo guardaste en tu máquina:

mvn install:install-file -Dfile=C:\Usuarios\Profesor\tiempoDescuento-1.0-SNAPSHOT.jar -DgroupId=es.eva.componentes -DartifactId=tiempoDescuento -Dversion=1.0 -Dpackaging=jar

Asegúrate de cambiar C:\Usuarios\Profesor\tiempoDescuento-1.0-SNAPSHOT.jar por la ruta correcta en tu máquina.

4. Verifica la instalación
Una vez que se haya ejecutado el comando, Maven habrá instalado el archivo .jar en tu repositorio local. Ahora podrás usarlo como una dependencia en cualquier proyecto de Maven.

📦 Opción alternativa: Uso manual del .jar
Si prefiere no utilizar Maven:

Compile el proyecto tiempo-descuento y copie el archivo tiempo-descuento-1.0.jar desde la carpeta target/ a una carpeta lib/ dentro del proyecto reservasExcursiones.

Desde NetBeans:

Haga clic derecho en reservasExcursiones → Propiedades → Libraries.

Añadir el .jar desde la carpeta lib/.

Ejecutar normalmente desde NetBeans.

Ambos proyectos están desarrollados en Java con Maven y preparados para ser fácilmente ejecutados y reutilizados.


Eva Lamas
GrupoId: es.eva.reservasexcursiones

Funcionalidades de la aplicación    
                   
 ReservasExcursiones es una aplicación realizada para que un usuario pueda darse ver las excursiones ofrecidas y darse de alta en la aplicación, registrándose si desea reservar alguna excursión.
                
Dispone de las siguientes opciones de menú: Clientes, Excursiones, Informes, Nosotros y ayuda.

Desde el menú Clientes podrás: Registrarse, Iniciar Sesión, Editar perfil, Darte de baja o Salir de la aplicación.
                                             
Desde Excursiones podrás: 
Filtrar y elegir las excursiones de la provincia que prefieras
y también Ver y escribir opiniones.

Desde Informes podrás: 
Descargar en PDF un informe de las reservas del usuario con sesión iniciada. (Envío el parámetro del id del cliente en particular)                                                                       Informe parametrizado
Descargar informe en PDF de todas las excursiones que ofrece la empresa.


En el menú Nosotros aparece un text area con todos los datos para contactar con la empresa.
                                  
En menú Ayuda tienes acceso a un text area con preguntas frecuentes y con un buscador por palabras.

Barra de herramientas: 
Contiene accesos más visuales y frecuentes. Funcionalidades: 
Icono Contactos: aparece un text area con todos los datos para contactar con la empresa.
Icono Ayuda: da acceso a un text area con preguntas frecuentes y con un buscador por palabras.
Icono salir: Para cerrar la aplicación. 
Botón Regístrate: Para darte de alta como usuario.
Icono InicioSesión: Para entrar en tu sesión y que se habiliten todas las funcionalidades propias de usuario.
Icono Carrito: Para ver  en una tabla todas tus reservas realizadas.
    


     Filtros para hacer más usable la aplicación:

Incorporo el botón inferior de Elige tus destinos al hacer clic en una provincia, se abre una ventana detallada con una lista de excursiones, incluyendo descripciones y precios, en lugar de saturar el JMenu con numerosos submenús. Este enfoque permite un menú principal más limpio y una interacción más completa e intuitiva. Las excursiones se muestran en un panel desplazable con un diseño y un aspecto visual atractivos, lo que moderniza la experiencia de la aplicación.
   Esta solución también ofrece escalabilidad: se pueden añadir tantas excursiones por provincia como se necesiten sin afectar la complejidad del menú principal. La ventana de registro es independiente e intuitiva, lo que permite dividir las responsabilidades.
Razones para incluir un filtro por provincia:

    • Mejora la usabilidad: Los usuarios interesados en excursiones en provincias específicas podrán encontrar lo que buscan de forma rápida y sencilla. 
    • Optimiza la búsqueda: Si tienes muchas excursiones, permitir filtrar por provincia ayuda a reducir la cantidad de resultados irrelevantes

    Por lo tanto, creo que esta mejora de diseño mejora la usabilidad, la separación de tareas y la escalabilidad. Es visualmente más atractivo y funcional, sin verse abrumados por los elementos del menú.                 
Al seleccionar una excursión vas a la pantalla de Reservar, donde aparece un tiempo que cuenta para atrás y aplica una oferta , un 25% de Dto., en función de si reservas antes de que se agote el tiempo o después.
Tambíén tiene la opción de guardar en un archivo, usando jFileChooser,  esa funcionalidad esta tanto en el carrito de las reservas como en Resultado de la selección de excursiones por provincia.                
                                   
Usabiliddad
	
Respecto a los colores elijo azul y amarillo por ser una excelente elección para accesibilidad y usabilidad, especialmente pensando en usuarios daltónicos:
    • El azul es un color frío, confiable y calmado, ideal para elementos de interacción y fondos.
    • El amarillo como color acento genera un contraste fuerte contra el azul, resaltando botones o íconos importantes.
    • Esta combinación es amigable con los tipos más comunes de daltonismo (protanopia y deuteranopia), ya que evita rojo-verde problemático.
 Informes con fotos que paso por parámetro, informes personalizados, parametrizados, para mayor utilidad del cliente y con ima´genes pasadas por parámetro para hacer la página más llamativa y visual
También pongo tooltips (textos que aparecen al poner el cursor sobre el icono) para que los usuarios tengan claridad en cada botón, independientemente del color.

Y Atajos de teclado en toda la parte de menús para acceso más rápido.

Utilizo un tipo de letra grande para personas con discapacidad visual y a la vez elegante.

    
Para mejorar la usabilidad y ofrecer una retroalimentación clara e inmediata al usuario, la aplicación utiliza componentes JOptionPane. Esto aporta las siguientes ventajas:
    • Comunicación directa: muestra mensajes informativos, advertencias o errores.
    • Respuesta rápida: informa al usuario sobre el resultado de sus acciones de inmediato.
    • Interfaz sencilla: no interfiere ni recarga la ventana principal.
    • Opciones claras: permite al usuario confirmar o cancelar acciones con facilidad.
    • Fácil de entender: utiliza ventanas emergentes estándar y familiares para el usuario.
    • Validación efectiva: permite detectar y corregir errores al instante (como campos vacíos o datos inválidos).
Gracias a esto, la experiencia del usuario es más fluida, comprensible y agradable.

                   
Lógica de la app

Centralizo toda la interacción con la base de datos en un paquete llamado BasedatosCliente , facilitando así:
    • El manejo de conexiones (abrir/cerrar).
    • Las consultas parametrizadas y transacciones.
    • La separación de responsabilidades, mejorando la mantenibilidad.
    • La posibilidad de cambiar la fuente de datos sin afectar el modelo ni la lógica de negocio.
                                                                                                                                        
                                

Por otro lado, para aplicar el modelo vista controlador (MVC) creo los paquetes: 

Modelo , donde gusrdo las clases de los objetos que se usarán.                      
es.eva.reservaexcursiones (La vista) , es.eva pensando ya en el dominio del negocio.
Controlador, donde están todos los métodos que pueden ser utilizados con frecuencia desde la vista.

Ventajas de usar MVC: Separación de responsabilidades
    • Modelo: maneja la lógica de negocio y los datos.
    • Vista: se encarga de la presentación de la información (interfaz de usuario).
    • Controlador: actúa como intermediario entre la Vista y el Modelo, gestionando eventos y actualizaciones.
 Esto hace que el código sea más limpio, organizado y mantenible.





        
                                                                                                                                     