package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EstoqueVisitorTest {

    @Test
    void deveExibirPerecivel() {
        Perecivel item = new Perecivel(1, "Leite", "10/06/2025");
        EstoqueVisitor visitor = new EstoqueVisitor();
        assertEquals("Perecivel{codigo=1, nome='Leite', dataValidade='10/06/2025'}", visitor.exibir(item));
    }

    @Test
    void deveExibirNaoPerecivel() {
        NaoPerecivel item = new NaoPerecivel(2, "Arroz", 150);
        EstoqueVisitor visitor = new EstoqueVisitor();
        assertEquals("NaoPerecivel{codigo=2, nome='Arroz', quantidadeEstoque=150}", visitor.exibir(item));
    }

    @Test
    void deveExibirRefrigerado() {
        Refrigerado item = new Refrigerado(3, "Sorvete", -18.0f);
        EstoqueVisitor visitor = new EstoqueVisitor();
        assertEquals("Refrigerado{codigo=3, nome='Sorvete', temperaturaMaxima=-18.0}", visitor.exibir(item));
    }
}
