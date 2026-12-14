// Alex 202384014054

/**
 * The shape of a capsid: how many proteins it has and which ones touch.
 *
 * O (Open/Closed): to add a new shape, write a new class that implements
 * this interface. Capsid and Game do not change.
 *
 * L (Liskov Substitution): every shape must keep these promises, so that
 * any shape can be used wherever an ICapsidShape is expected:
 *   1. every neighbour number is between 0 and size() - 1,
 *   2. a protein is never its own neighbour,
 *   3. if A is next to B, then B is next to A.
 * ShapeCheck tests these promises.
 */
public interface ICapsidShape {
    String name();

    int size();

    int[] neighbours(int protein);
}
