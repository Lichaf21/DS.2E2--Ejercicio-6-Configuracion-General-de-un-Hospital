# DS.2E2--Ejercicio-6-Configuracion-General-de-un-Hospital
#### **Explicación y Razonamiento de la Solución (para documentar):**

&gt; **Razonamiento:** Para compartir los parámetros administrativos del hospital entre recepción y consultorios sin inconsistencias ni creaciones prematuras en memoria, se implementó `ConfiguracionHospital` mediante **Singleton con inicialización diferida**.

* **Carga bajo Demanda (** **Lazy Initialization** **):** La estructura `Holder` asegura que la clase de configuración no consuma recursos hasta que se invoque `getInstancia()`.
* **Comprobación de Instancia Única:** Se añadió un contador interno (`INSTANCIAS_CREADAS`) para certificar que el constructor privado se ejecute una sola vez durante toda la ejecución de la aplicación.
* **Integridad de Datos:** El método `configurar` está sincronizado y asegura que la hora de cierre sea posterior a la de apertura y la duración de los turnos sea positiva, reflejando los cambios al instante en todos los módulos conectados.

<img width="1280" height="248" alt="captura" src="https://github.com/user-attachments/assets/e12fc5b1-5457-41e6-be5b-530023e8dd61" />
