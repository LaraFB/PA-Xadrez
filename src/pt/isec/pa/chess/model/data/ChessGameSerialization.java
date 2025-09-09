package pt.isec.pa.chess.model.data;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public final class ChessGameSerialization{

    private ChessGameSerialization(){}

    public static void serializeChessGame(ChessGame game, String file)
    {
        try(ObjectOutputStream oos = new ObjectOutputStream((new FileOutputStream(file))))
        {
            oos.writeObject(game);
        }
        catch (Exception _)
        {

        }
    }

    public static ChessGame deserializeChessGame(String file)
    {
        try(ObjectInputStream ois = new ObjectInputStream((new FileInputStream(file))))
        {
            return (ChessGame) ois.readObject();
        }catch (Exception _)
        {

        }
        return null;
    }
}
