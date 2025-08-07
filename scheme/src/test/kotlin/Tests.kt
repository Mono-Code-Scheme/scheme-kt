import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.monocode.scheme.scheme.ColorId
import org.monocode.scheme.scheme.getLynxColor
import org.monocode.scheme.scheme.getLynxPalette
import org.monocode.scheme.scheme.getMonoCodeScheme
import org.monocode.scheme.scheme.getPantherColor
import org.monocode.scheme.scheme.getPantherPalette

class Tests {
    @Test
    fun pantherNames(){
        assertEquals(getPantherColor(ColorId.N0).name, "n0")
        assertEquals(getPantherColor(ColorId.N1).name, "n1")
        assertEquals(getPantherColor(ColorId.N2).name, "n2")
        assertEquals(getPantherColor(ColorId.N3).name, "n3")
        assertEquals(getPantherColor(ColorId.N4).name, "n4")
        assertEquals(getPantherColor(ColorId.T0).name, "t0")
        assertEquals(getPantherColor(ColorId.T1).name, "t1")
        assertEquals(getPantherColor(ColorId.T2).name, "t2")
        assertEquals(getPantherColor(ColorId.T3).name, "t3")
        assertEquals(getPantherColor(ColorId.Red).name, "red")
        assertEquals(getPantherColor(ColorId.Orange).name, "orange")
        assertEquals(getPantherColor(ColorId.Yellow).name, "yellow")
        assertEquals(getPantherColor(ColorId.Green).name, "green")
        assertEquals(getPantherColor(ColorId.NeonGreen).name, "neon-green")
        assertEquals(getPantherColor(ColorId.Blue).name, "blue")
        assertEquals(getPantherColor(ColorId.Cyan).name, "cyan")
        assertEquals(getPantherColor(ColorId.Purple).name, "purple")
        assertEquals(getPantherColor(ColorId.Pink).name, "pink")
    }

    @Test
    fun lynxNames(){
        assertEquals(getLynxColor(ColorId.N0).name, "n0")
        assertEquals(getLynxColor(ColorId.N1).name, "n1")
        assertEquals(getLynxColor(ColorId.N2).name, "n2")
        assertEquals(getLynxColor(ColorId.N3).name, "n3")
        assertEquals(getLynxColor(ColorId.N4).name, "n4")
        assertEquals(getLynxColor(ColorId.T0).name, "t0")
        assertEquals(getLynxColor(ColorId.T1).name, "t1")
        assertEquals(getLynxColor(ColorId.T2).name, "t2")
        assertEquals(getLynxColor(ColorId.T3).name, "t3")
        assertEquals(getLynxColor(ColorId.Red).name, "red")
        assertEquals(getLynxColor(ColorId.Orange).name, "orange")
        assertEquals(getLynxColor(ColorId.Yellow).name, "yellow")
        assertEquals(getLynxColor(ColorId.Green).name, "green")
        assertEquals(getLynxColor(ColorId.NeonGreen).name, "neon-green")
        assertEquals(getLynxColor(ColorId.Blue).name, "blue")
        assertEquals(getLynxColor(ColorId.Cyan).name, "cyan")
        assertEquals(getLynxColor(ColorId.Purple).name, "purple")
        assertEquals(getLynxColor(ColorId.Pink).name, "pink")
    }

    @Test
    fun palette(){
        println("Panther Palette")
        println(getPantherPalette().toString())

        println("\n\nLynx Palette")
        println(getLynxPalette().toString())

        println("\n\nMonoCode Scheme")
        println(getMonoCodeScheme().toString())
    }
}