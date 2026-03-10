# 🔐 Cifrado César en Java

Este proyecto es una implementación eficiente del **Cifrado César**, uno de los métodos de codificación más antiguos y sencillos. La aplicación permite tanto **cifrar** como **descifrar** mensajes de texto manteniendo la integridad de los caracteres especiales y espacios.

---

## 🏗️ Estructura del Proyecto

El código está organizado siguiendo principios de **Programación Orientada a Objetos (POO)**, dividido en dos paquetes principales para separar la lógica de negocio de la interfaz:

* **`com.cesar.modelo`**: Contiene la clase `Mensaje.java`, donde reside toda la lógica algorítmica.
* **`com.cesar.principal`**: Contiene la clase `Principal.java`, encargada de la interacción con el usuario mediante la consola.



---

## 🚀 Características Principales

### ⚡ Optimización con StringBuilder
Para el procesamiento de los textos, se ha utilizado la clase **`StringBuilder`** en lugar de concatenaciones de `String` convencionales. 
* **Beneficio:** Al ser `StringBuilder` una clase mutable, el programa es mucho más eficiente en el uso de memoria, evitando la creación de múltiples objetos intermedios durante el proceso de cifrado.

### 🔓 Función de Descifrado
El proyecto incluye un método específico para el **descifrado**. Utiliza la lógica inversa del desplazamiento:
$$D_n(x) = (x - n) \pmod{26}$$
Esto permite recuperar el mensaje original de forma exacta introduciendo la misma clave (desplazamiento) utilizada para cifrar.

---

## 🛠️ Instalación y Ejecución

1. **Clonar el repositorio:**
   ```bash
   git clone [https://github.com/tu-usuario/cifrado-cesar-java.git](https://github.com/tu-usuario/cifrado-cesar-java.git)
