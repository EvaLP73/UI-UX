📄 Instrucciones para ejecutar el proyecto reservasExcursiones con el componente tiempo-descuento


Este proyecto está dividido en dos módulos independientes:

Componente personalizado: tiempo-descuento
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