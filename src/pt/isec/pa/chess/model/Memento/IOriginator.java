package pt.isec.pa.chess.model.Memento;

public interface IOriginator {
    IMemento save();
    void restore(IMemento memento);
}
