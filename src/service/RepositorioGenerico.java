package service;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

class RepositorioGenerico<T> {
    private final Map<Integer, T> registros = new LinkedHashMap<>();

    boolean cadastrar(int codigo, T registro) {
        return registros.putIfAbsent(codigo, registro) == null;
    }

    T buscar(int codigo) {
        return registros.get(codigo);
    }

    Collection<T> listar() {
        return Collections.unmodifiableCollection(registros.values());
    }

    int quantidade() {
        return registros.size();
    }
}
