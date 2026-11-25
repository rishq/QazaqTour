package defpackage;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class qay implements Sequence {
    public final /* synthetic */ byte a = 0;
    public final Sequence b;
    public final b4e c;

    public qay(Sequence sequence, Function1 function1) {
        sequence.getClass();
        this.b = sequence;
        this.c = function1;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new pay(this);
            default:
                return new chl(this);
        }
    }

    public qay(s6d s6dVar, nl6 nl6Var) {
        this.b = s6dVar;
        this.c = nl6Var;
    }
}
