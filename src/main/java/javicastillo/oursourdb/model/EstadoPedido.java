package javicastillo.oursourdb.model;

/** Ciclo de vida de un pedido simulado (no hay pasarela de pago real en el MVP). */
public enum EstadoPedido {
    SOLICITADO,
    EN_PREPARACION,
    ENTREGADO,
    CANCELADO
}
