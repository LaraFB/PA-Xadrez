package pt.isec.pa.chess.model.Memento;

public interface IMemento {
    default Object getSnapshot() {return null;}
}
