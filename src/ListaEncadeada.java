public class ListaEncadeada {
    private No primeiroElemento;
    private No ultimoElemento;
    public ListaEncadeada() {
        primeiroElemento = null;
        ultimoElemento = null;
    }

    public void adicionarElemento(String elemento) {
        if(primeiroElemento == null &&  ultimoElemento == null) {
            No n = new No(elemento);
            primeiroElemento = n;
            ultimoElemento = n;

        }else{
            No n = new No(elemento);
            ultimoElemento.proximo = n;
            ultimoElemento = n;
        }
    }

    public void listarTodos() {
        No item = primeiroElemento;
        while (item != null){
            System.out.print(item.elemento);
            item = item.proximo;
        }
    }

    public String buscarElemento(String elemento) {
        String retorno = null;
        No item = primeiroElemento;

        while (item != null){
            if (item.elemento.equals(elemento)){
                retorno = item.elemento;
                break;
            }
            item = item.proximo;
        }
        return  retorno;
    }

    public Boolean excluirElemento(String elemento) {
        No item = primeiroElemento;
        No itemaux = ultimoElemento;
        while(item != null){
            if (item.elemento.equalsIgnoreCase(elemento)){
                if(primeiroElemento == item){
                    if(item.proximo != null){
                        primeiroElemento = primeiroElemento.proximo;
                    } else{
                        primeiroElemento = null;
                        ultimoElemento = null;
                    }
                } else{
                    if(ultimoElemento == item){
                        ultimoElemento = itemaux;
                        itemaux.proximo = null;
                    } else{
                        itemaux.proximo = item.proximo;
                    }
                }
            }
            return  true;
        }
        itemaux = item;
        item = item.proximo;

        return false;
    }
}
