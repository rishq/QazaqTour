package defpackage;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class s6d implements Sequence {
    public final Sequence a;
    public final Function1 b;
    public final Function1 c;

    public s6d(Sequence sequence, Function1 function1, Function1 function2) {
        sequence.getClass();
        function1.getClass();
        this.a = sequence;
        this.b = function1;
        this.c = function2;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        return new r6d(this);
    }
}
