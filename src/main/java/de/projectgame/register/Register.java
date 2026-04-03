package de.projectgame.register;

/**
 * Register-Interface, Registers sind dazu da bestimmte Elemente des Spiels die sich im
 * Verhalten ähneln, besser zusammenzufassen.
 * <pre>
 *  Zum Beispiel Items in diesem Spiel:
 *  Items verhalten sich alle gleich, sie werden fallengelassen und können aufgehoben werden
 *  Beim Fallenlassen soll etwas in der Szene hinzugefügt werden und lediglich beim aufheben
 *  passiert etwas anderes. Statt, dass man beim Erstellen eines neuen Items, dieses auch
 *  irgendwie in das Spiel reinbekommen muss, wurden Register erstellt. Sie werden so
 *  geschrieben dass sie automatisch eine neue Klasse vom Typ Item mit der Annotation
 *  ItemAdder dem Spiel hinzufügen. Der Programmierer muss lediglich die Klasse erstellen,
 *  diese richtig erben lassen und die passende Annotation hinzufügen.
 *
 *  <h2>ÜBERLEGUNG</h2>
 *      Annotation für Register und eine Art RegisterHandler zu verwirklichen. Dieser Handler schaut per Annoation
 *      nach alles Registern und ruft bei allen einmal die scanAndRegister-Methode auf
 *
 *
 * </pre>
 *
 */
public interface Register {
    /** Methode die nach den nötigen Klassen,Methoden,Attributen,etc sucht
     * meist per Refection*/
    void scanAndRegister();
}
