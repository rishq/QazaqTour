package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.google.android.filament.Engine;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yuu {
    public final SnapshotStateList a;
    public final cfz b;
    public final t6l c;
    public final Engine d;
    public final g6d e;
    public final ofy f;
    public final yuf g;
    public final e6x h;
    public final m4w i;
    public final e6x j;
    public final e6x k;

    public yuu(SnapshotStateList snapshotStateList, cfz cfzVar, t6l t6lVar, Engine engine, g6d g6dVar, ofy ofyVar, uz4 uz4Var, to6 to6Var) {
        snapshotStateList.getClass();
        cfzVar.getClass();
        t6lVar.getClass();
        g6dVar.getClass();
        ofyVar.getClass();
        uz4Var.getClass();
        to6Var.getClass();
        this.a = snapshotStateList;
        this.b = cfzVar;
        this.c = t6lVar;
        this.d = engine;
        this.e = g6dVar;
        this.f = ofyVar;
        this.g = new yuf(uz4Var);
        this.h = al6.O(Boolean.FALSE);
        this.i = cn1.c(0, 0, null, 7);
        this.j = al6.O(null);
        this.k = al6.O(null);
        ln1.f0(to6Var, null, null, new egt(this, null, (byte) 12), 3);
    }

    public final Object a(boolean z, Continuation continuation) throws Throwable {
        tfj tfjVarA = this.f.a();
        SnapshotStateList snapshotStateList = this.a;
        tfj.i(tfjVarA, "ArFinder-SceneNodeManipulator", fbu.f(snapshotStateList.size(), "Destroying nodes count "), null, 12);
        Boolean bool = Boolean.FALSE;
        e6x e6xVar = this.h;
        e6xVar.getClass();
        e6xVar.m(null, bool);
        d5 d5VarC = cn3.W(snapshotStateList).c();
        snapshotStateList.clear();
        Iterator<E> it = d5VarC.iterator();
        while (it.hasNext()) {
            ((l4n) it.next()).a();
        }
        g6d g6dVar = this.e;
        g6dVar.a.clear();
        nqw nqwVar = (nqw) g6dVar.b;
        dr9 dr9Var = dr9.c;
        nqwVar.setValue(dr9Var);
        e6x e6xVar2 = g6dVar.c;
        e6xVar2.getClass();
        e6xVar2.m(null, dr9Var);
        if (!z) {
            return Unit.a;
        }
        Unit unit = Unit.a;
        Object objEmit = this.i.emit(unit, continuation);
        return objEmit == vo6.COROUTINE_SUSPENDED ? objEmit : unit;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!yuu.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        yuu yuuVar = (yuu) obj;
        return Intrinsics.f(this.a, yuuVar.a) && Intrinsics.f(this.b, yuuVar.b) && Intrinsics.f(this.c, yuuVar.c) && this.d.equals(yuuVar.d) && Intrinsics.f(this.e, yuuVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }
}
