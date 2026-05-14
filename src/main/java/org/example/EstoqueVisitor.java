package org.example;

public class EstoqueVisitor implements Visitor {

    public String exibir(ItemEstoque item) {
        return item.aceitar(this);
    }

    public String exibirPerecivel(Perecivel perecivel) {
        return "Perecivel{" +
                "codigo=" + perecivel.getCodigo() +
                ", nome='" + perecivel.getNome() + '\'' +
                ", dataValidade='" + perecivel.getDataValidade() + '\'' +
                '}';
    }

    public String exibirNaoPerecivel(NaoPerecivel naoPerecivel) {
        return "NaoPerecivel{" +
                "codigo=" + naoPerecivel.getCodigo() +
                ", nome='" + naoPerecivel.getNome() + '\'' +
                ", quantidadeEstoque=" + naoPerecivel.getQuantidadeEstoque() +
                '}';
    }

    public String exibirRefrigerado(Refrigerado refrigerado) {
        return "Refrigerado{" +
                "codigo=" + refrigerado.getCodigo() +
                ", nome='" + refrigerado.getNome() + '\'' +
                ", temperaturaMaxima=" + refrigerado.getTemperaturaMaxima() +
                '}';
    }
}
