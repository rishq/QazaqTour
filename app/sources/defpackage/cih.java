package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cih {
    public final trw a;
    public dih b;
    public kmd c;

    public cih(trw trwVar) {
        this.a = trwVar;
    }

    public final dih a() {
        dih dihVar = this.b;
        if (dihVar != null) {
            return dihVar;
        }
        Intrinsics.l("keyboardActions");
        throw null;
    }

    public final boolean b(int i) {
        Function1 function1;
        trw trwVar;
        if (i == 7) {
            function1 = a().a;
        } else if (i == 2) {
            function1 = a().b;
        } else if (i == 6) {
            function1 = a().c;
        } else {
            if (i == 5) {
                a();
            } else if (i == 3) {
                function1 = a().d;
            } else if (i == 4) {
                a();
            } else if (i != 1 && i != 0) {
                k530.f("invalid ImeAction");
                return false;
            }
            function1 = null;
        }
        if (function1 != null) {
            function1.invoke(this);
            return true;
        }
        if (i == 6) {
            kmd kmdVar = this.c;
            if (kmdVar != null) {
                ((omd) kmdVar).h(1, true);
                return true;
            }
            Intrinsics.l("focusManager");
            throw null;
        }
        if (i != 5) {
            if (i != 7 || (trwVar = this.a) == null) {
                return false;
            }
            ((ou8) trwVar).a();
            return true;
        }
        kmd kmdVar2 = this.c;
        if (kmdVar2 != null) {
            ((omd) kmdVar2).h(2, true);
            return true;
        }
        Intrinsics.l("focusManager");
        throw null;
    }
}
