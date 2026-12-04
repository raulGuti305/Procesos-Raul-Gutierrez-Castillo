# Practica UD2 - semaforos e hilos

## 1. ¿Qué hilos hay y cuántos de cada tipo? ¿Quién los crea y quién espera a quién?
Habrá 3 tipos de hilos que són pizzero, bocadillero y cliente. El numero de hilos variará en cada ejecución pero mínimo serán 3. uno por tipo y tantos hilos de cliente como quiera el usuario al iniciar el programa. Los clientes esperan a los cocineros y los cocineros esperan a que cierre el restaurante que espera a que no haya clientes

## 2. ¿Qué variables comparten varios hilos? Para cada una: quién la lee y quién la modifica.
Las variables que comparten son la cantidad de bocadillos y de pizzas, la caja y la paertura del restaurante. El restaurante los tiene, los cocineros los hacen y el cliente los compra. Lo modifican cliene y cocineros y el restaurante solo la lee. Los temporizadores son independientes y no se chocan entre ellos.

## 3. ¿Cuántos semáforos necesitáis, con qué valor inicial, y qué protege cada uno?
Se necesitan (para hacer una solcuion correcta y escalable) 4 semáforos (todos con 1). Un semaforo para la cola general del puesto y otro semaforo para el mostrador. En la cola general se gestiona que cliente pasa al mostrador y en el semaforo del mostrador se gestiona si el cliente obtiene o espera los productos (solucion doble. dos por cola). Para esto tenemos que separar primero los clientes por pedido 

## 4. Escribid el run() del cliente en pseudocódigo y marcad dónde va cada acquire() y cada release() .

```Java

class cliente() {
    run() {
        
        if (!bocata) {
            opcion = pizza
        }
        
        while (opcion pedidos < opcion pedir) {
            semaforo_opcion.acquire()
            opcion disponibles --
            opcion pedidos ++

            if (opcion disponibles <= 0) {
                semaforo_opcion.realese()
                wait(10s)
            } 
        }
        caja restaurante += opcion pedida * precio opcion
        sem.realese()
    }
}

```
## 5. El cliente al que le faltan productos espera 10 segundos. ¿Lo hace antes o después de soltar el mostrador? ¿Qué pasaría en el otro caso?
lo hace despues de soltar. si lo hiciera antes el pizzero no podria acceder al numero de pizzas y tardaria 10s adiconales en dejar la pizza al mostrador

## 6. ¿Cómo se entera el pizzero de que el restaurante ha cerrado? ¿Cuándo y quién lo cierra?
Cuando no quedan clientes, un booleano propio del restaurante (isOpen) se pone a false (no quedan clientes) y entonces, a la proxima vuelta que terminen los cocineros y si no tienen pedidos restantes, pararán.
