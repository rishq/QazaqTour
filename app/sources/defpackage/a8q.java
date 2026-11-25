package defpackage;

import android.content.ContentResolver;
import android.net.Uri;
import com.qazaqtour.review.flow.ui.ReviewFlowConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a8q extends bl20 implements a6x {
    public final /* synthetic */ b6x c;
    public final rle d;
    public final fn3 e;
    public final qq2 f;
    public final ijc g;
    public final tfj h;
    public final gn3 i;
    public final us5 j;
    public final io6 k;
    public final ihm l;
    public final gwe m;
    public final iwp n;
    public final hwp o;
    public final x66 p;
    public final jo4 q;
    public final ReviewFlowConfig r;
    public final cl20 s;
    public final eh4 t;
    public final m4w u;

    public a8q(spu spuVar, rle rleVar, fn3 fn3Var, qq2 qq2Var, ijc ijcVar, tfj tfjVar, gn3 gn3Var, us5 us5Var, io6 io6Var, ihm ihmVar, gwe gweVar, iwp iwpVar, hwp hwpVar, x66 x66Var, jo4 jo4Var) {
        rleVar.getClass();
        tfjVar.getClass();
        io6Var.getClass();
        jo4Var.getClass();
        this.c = new b6x(wbq.h);
        this.d = rleVar;
        this.e = fn3Var;
        this.f = qq2Var;
        this.g = ijcVar;
        this.h = tfjVar;
        this.i = gn3Var;
        this.j = us5Var;
        this.k = io6Var;
        this.l = ihmVar;
        this.m = gweVar;
        this.n = iwpVar;
        this.o = hwpVar;
        this.p = x66Var;
        this.q = jo4Var;
        ReviewFlowConfig reviewFlowConfig = (ReviewFlowConfig) spuVar.b.h("REVIEW_CONFIG");
        this.r = reviewFlowConfig == null ? ReviewFlowConfig.j : reviewFlowConfig;
        cl20 cl20Var = new cl20(this);
        this.s = cl20Var;
        this.t = j740.S(cl20Var.c);
        Continuation continuation = null;
        this.u = cn1.c(0, 0, null, 7);
        ln1.f0(a930.G(this), io6Var, null, new z7q(this, continuation, (byte) 6), 2);
        ln1.f0(a930.G(this), io6Var, null, new z7q(this, continuation, (byte) 7), 2);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00bf  */
    public final void B6(List list, boolean z) {
        Object value;
        wbq wbqVarU4;
        qt qtVar;
        List list2 = !list.isEmpty() ? list : null;
        tfj tfjVar = this.h;
        if (list2 == null) {
            tfj.i(tfjVar, "PhotoGalleryViewModel", "addPhotos: empty uri list, not adding photos", null, 12);
            Unit unit = Unit.a;
            return;
        }
        tfj.i(tfjVar, "PhotoGalleryViewModel", "addPhotos: uriList " + list + ", replaceExisting: " + z, null, 12);
        ptv ptvVar = new ptv();
        b6x b6xVar = this.c;
        if (!z) {
            ptvVar.addAll(((wbq) b6xVar.d.b.getValue()).b);
        }
        List list3 = list2;
        ArrayList arrayList = new ArrayList(jz4.q(10, list3));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            String string = ((Uri) it.next()).toString();
            string.getClass();
            arrayList.add(new nt((Long) 0L, string, false, 12));
        }
        ptvVar.addAll(arrayList);
        Set setD = this.i.d(luv.a(ptvVar));
        Set set = setD;
        if ((set instanceof Collection) && set.isEmpty()) {
            ArrayList arrayListO0 = CollectionsKt.O0(setD);
            qtVar = (qt) CollectionsKt.firstOrNull(arrayListO0);
            if (qtVar != null) {
                qtVar.b(true);
            }
            setD = CollectionsKt.Q0(arrayListO0);
        } else {
            Iterator it2 = set.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    ArrayList arrayListO1 = CollectionsKt.O0(setD);
                    qtVar = (qt) CollectionsKt.firstOrNull(arrayListO1);
                    if (qtVar != null) {
                        qtVar.b(true);
                    }
                    setD = CollectionsKt.Q0(arrayListO1);
                } else if (((qt) it2.next()).a()) {
                }
            }
        }
        b6xVar.getClass();
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            ((wbq) b6xVar.U4()).getClass();
            wbqVarU4 = U4();
            this.j.getClass();
        } while (!e6xVar.k(value, us5.o(setD, wbqVarU4)));
    }

    @Override // defpackage.a6x
    /* JADX INFO: renamed from: C6, reason: merged with bridge method [inline-methods] */
    public final wbq U4() {
        return (wbq) this.c.U4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D6(m7q m7qVar) {
        Object value;
        wbq wbqVarU4;
        Object value2;
        wbq wbqVarU5;
        Object next;
        Object value3;
        wbq wbqVarU6;
        Object value4;
        wbq wbqVarU7;
        m7qVar.getClass();
        tfj tfjVar = this.h;
        Continuation continuation = null;
        tfj.i(tfjVar, "PhotoGalleryViewModel", "Handling photo gallery event " + m7qVar, null, 12);
        byte b = 3;
        if (m7qVar instanceof b7q) {
            ln1.f0(a930.G(this), null, null, new z7q(this, continuation, (byte) 8), 3);
            return;
        }
        byte b2 = 1;
        if (m7qVar instanceof c7q) {
            B6(((c7q) m7qVar).a, true);
            return;
        }
        boolean z = m7qVar instanceof d7q;
        io6 io6Var = this.k;
        byte b3 = 2;
        Object[] objArr = 0;
        us5 us5Var = this.j;
        b6x b6xVar = this.c;
        if (z) {
            d7q d7qVar = (d7q) m7qVar;
            w9w w9wVar = d7qVar.a;
            ContentResolver contentResolver = d7qVar.b;
            w9w w9wVar2 = w9w.GRANTED;
            qq2 qq2Var = this.f;
            if (w9wVar == w9wVar2 && ((Boolean) qq2Var.a.getValue(qq2Var, qq2.b[0])).booleanValue()) {
                ln1.f0(a930.G(this), io6Var, null, new xz0(this, contentResolver, false, null), 2);
                return;
            }
            qq2Var.a.setValue(qq2Var, qq2.b[0], Boolean.FALSE);
            b6xVar.getClass();
            e6x e6xVar = b6xVar.c;
            do {
                value4 = e6xVar.getValue();
                ((wbq) b6xVar.U4()).getClass();
                wbqVarU7 = U4();
                us5Var.getClass();
            } while (!e6xVar.k(value4, us5.n(true, wbqVarU7)));
            return;
        }
        if (m7qVar instanceof g7q) {
            if (!this.r.e) {
                ln1.f0(a930.G(this), null, null, new z7q(this, continuation, objArr == true ? 1 : 0), 3);
            }
            b6xVar.getClass();
            e6x e6xVar2 = b6xVar.c;
            do {
                value3 = e6xVar2.getValue();
                ((wbq) b6xVar.U4()).getClass();
                wbqVarU6 = U4();
                us5Var.getClass();
                wbqVarU6.getClass();
            } while (!e6xVar2.k(value3, wbq.c(wbqVarU6, null, false, 0L, null, false, 111)));
            return;
        }
        if (m7qVar instanceof e7q) {
            ln1.f0(a930.G(this), io6Var, null, new xko((Object) this, (Object) ((e7q) m7qVar).a, continuation, (byte) 27), 2);
            return;
        }
        if (m7qVar instanceof f7q) {
            qt qtVar = ((f7q) m7qVar).a;
            tfj.i(tfjVar, "PhotoGalleryViewModel", "removePhoto: photoItem " + qtVar, null, 12);
            ArrayList arrayListO0 = CollectionsKt.O0(((wbq) b6xVar.d.b.getValue()).b);
            Iterator it = arrayListO0.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.f(qtVar.a, ((qt) next).a));
            qt qtVar2 = (qt) next;
            boolean zA = qtVar2 != null ? qtVar2.a() : false;
            oz4.A(arrayListO0, new egn((Object) qtVar, (byte) 18));
            if (zA) {
                tfj.i(tfjVar, "PhotoGalleryViewModel", "removePhoto: removed photo was cover photo", null, 12);
                qt qtVar3 = (qt) CollectionsKt.firstOrNull(arrayListO0);
                if (qtVar3 != null) {
                    tfj.i(tfjVar, "PhotoGalleryViewModel", "removePhoto: new cover photo " + qtVar3, null, 12);
                    qtVar3.b(true);
                }
            }
            b6xVar.I4(new voi(this, arrayListO0, qtVar));
            return;
        }
        if (!(m7qVar instanceof j7q)) {
            if (m7qVar instanceof k7q) {
                ln1.f0(a930.G(this), null, null, new z7q(this, continuation, (byte) 9), 3);
                return;
            }
            if (!(m7qVar instanceof l7q)) {
                k530.a();
                return;
            }
            l7q l7qVar = (l7q) m7qVar;
            tfj.i(tfjVar, "PhotoGalleryViewModel", "updateCoverPhoto: photoItem " + l7qVar, null, 12);
            ArrayList<qt> arrayListO1 = CollectionsKt.O0(((wbq) b6xVar.d.b.getValue()).b);
            ArrayList arrayList = new ArrayList(jz4.q(10, arrayListO1));
            for (qt qtVar4 : arrayListO1) {
                qtVar4.b(Intrinsics.f(l7qVar.a.a, qtVar4.a));
                arrayList.add(qtVar4);
            }
            Set setD = this.i.d(CollectionsKt.Q0(arrayList));
            e6x e6xVar3 = b6xVar.c;
            do {
                value = e6xVar3.getValue();
                ((wbq) b6xVar.U4()).getClass();
                wbqVarU4 = U4();
                us5Var.getClass();
            } while (!e6xVar3.k(value, us5.o(setD, wbqVarU4)));
            return;
        }
        j7q j7qVar = (j7q) m7qVar;
        byte b4 = 4;
        if (!(j7qVar instanceof h7q)) {
            if (!(j7qVar instanceof i7q)) {
                k530.a();
                return;
            }
            int i = y7q.a[((i7q) j7qVar).a.ordinal()];
            if (i == 1) {
                ln1.f0(a930.G(this), null, null, new z7q(this, continuation, (byte) 5), 3);
                return;
            }
            if (i == 2) {
                ln1.f0(a930.G(this), null, null, new z7q(this, continuation, b), 3);
                return;
            } else if (i == 3 || i == 4) {
                ln1.f0(a930.G(this), null, null, new z7q(this, continuation, b4), 3);
                return;
            } else {
                k530.a();
                return;
            }
        }
        h7q h7qVar = (h7q) j7qVar;
        w9w w9wVar3 = h7qVar.a;
        ContentResolver contentResolver2 = h7qVar.b;
        int i2 = y7q.a[w9wVar3.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                ln1.f0(a930.G(this), null, null, new z7q(this, continuation, b2), 3);
                return;
            } else if (i2 == 3 || i2 == 4) {
                ln1.f0(a930.G(this), null, null, new z7q(this, continuation, b3), 3);
                return;
            } else {
                k530.a();
                return;
            }
        }
        b6xVar.getClass();
        e6x e6xVar4 = b6xVar.c;
        do {
            value2 = e6xVar4.getValue();
            ((wbq) b6xVar.U4()).getClass();
            wbqVarU5 = U4();
            us5Var.getClass();
        } while (!e6xVar4.k(value2, us5.n(false, wbqVarU5)));
        ln1.f0(a930.G(this), io6Var, null, new xz0(this, contentResolver2, true, null), 2);
        Unit unit = Unit.a;
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }
}
