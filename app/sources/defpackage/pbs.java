package defpackage;

import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailFragment;
import com.qazaqtour.qazaqtour.ui.recordingshare.RecordingShareFragment;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pbs extends v4e implements Function0 {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pbs(bvt bvtVar) {
        super(0, bvtVar, bvt.class, "onClosed", "onClosed()V", 0);
        this.b = (byte) 18;
    }

    /* JADX WARN: Code duplicated, block: B:76:0x01d4  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        int i;
        int i2;
        Object value2;
        i5t i5tVar;
        Object value3;
        Object value4;
        Continuation continuation = null;
        switch (this.b) {
            case 0:
                ((g5q) this.receiver).E6();
                return Unit.a;
            case 1:
                ((g5q) this.receiver).E6();
                return Unit.a;
            case 2:
                e6x e6xVar = (e6x) ((dfs) this.receiver).u.n;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, kds.a((kds) value, false, false, null, null, null, null, false, false, false, null, 767)));
                return Unit.a;
            case 3:
                RecordingDetailFragment recordingDetailFragment = (RecordingDetailFragment) this.receiver;
                recordingDetailFragment.getClass();
                recordingDetailFragment.h0(new zas(recordingDetailFragment, (byte) 14));
                return Unit.a;
            case 4:
                hz0 hz0Var = ((RecordingShareFragment) this.receiver).k;
                if (hz0Var != null) {
                    hz0Var.b(new iyv(null, 3));
                    return Unit.a;
                }
                Intrinsics.l("analyticsLogger");
                throw null;
            case 5:
                ((g4k) ((a2k) this.receiver)).O6();
                return Unit.a;
            case 6:
                ums umsVar = (ums) this.receiver;
                cl20 cl20Var = umsVar.h;
                umsVar.e.getClass();
                cl20Var.b(nms.b);
                return Unit.a;
            case 7:
                ((sms) this.receiver).a.b(new iyv(null, 3));
                return Unit.a;
            case 8:
                eos eosVar = (eos) this.receiver;
                eosVar.getClass();
                List parameters = eosVar.getParameters();
                if (fos.I(eosVar)) {
                    Member memberB = eosVar.v().b();
                    Constructor constructor = memberB instanceof Constructor ? (Constructor) memberB : null;
                    if (constructor == null || !d0f.y0(constructor)) {
                        i = 0;
                    } else {
                        i = 1;
                    }
                } else {
                    i = 0;
                }
                int size = (eosVar.isSuspend() ? 1 : 0) + parameters.size() + i;
                List<vfh> list = parameters;
                if ((list instanceof Collection) && list.isEmpty()) {
                    i2 = 0;
                } else {
                    i2 = 0;
                    for (vfh vfhVar : list) {
                        if (vfhVar.b() == ufh.VALUE || vfhVar.b() == ufh.CONTEXT) {
                            i2++;
                            if (i2 < 0) {
                                iz4.o();
                                throw null;
                            }
                        }
                    }
                }
                int i3 = ((i2 + i) + 31) / 32;
                Object[] objArr = new Object[size + i3 + 1];
                for (vfh vfhVar2 : list) {
                    if (vfhVar2.G() && !xa20.i(vfhVar2.getType())) {
                        objArr[vfhVar2.getIndex()] = xa20.f(d3j.M(vfhVar2.getType()));
                    } else if (vfhVar2.D()) {
                        objArr[vfhVar2.getIndex()] = fos.u(vfhVar2.getType());
                    }
                }
                for (int i4 = 0; i4 < i3; i4++) {
                    objArr[size + i4] = 0;
                }
                return objArr;
            case 9:
                h5t h5tVar = (h5t) this.receiver;
                h5tVar.getClass();
                ln1.f0(a930.G(h5tVar), null, null, new tqg(h5tVar, continuation, (byte) 24), 3);
                return Unit.a;
            case 10:
                h5t h5tVar2 = (h5t) this.receiver;
                h5tVar2.getClass();
                ln1.f0(a930.G(h5tVar2), null, null, new bio((Object) h5tVar2, continuation, (byte) 29), 3);
                return Unit.a;
            case 11:
                b6x b6xVar = ((h5t) this.receiver).c;
                e6x e6xVar2 = b6xVar.c;
                do {
                    value2 = e6xVar2.getValue();
                    i5tVar = (i5t) b6xVar.U4();
                    i5tVar.getClass();
                } while (!e6xVar2.k(value2, i5t.c(i5tVar, 0L, null, null, null, false, 15)));
                return Unit.a;
            case 12:
                e6x e6xVar3 = ((s5t) this.receiver).e;
                do {
                    value3 = e6xVar3.getValue();
                } while (!e6xVar3.k(value3, new t5t(false)));
                return Unit.a;
            case 13:
                ((s5t) this.receiver).B6();
                return Unit.a;
            case 14:
                e6x e6xVar4 = ((s5t) this.receiver).e;
                do {
                    value4 = e6xVar4.getValue();
                } while (!e6xVar4.k(value4, new t5t(false)));
                return Unit.a;
            case 15:
                ((s5t) this.receiver).B6();
                return Unit.a;
            case 16:
                sb60 sb60Var = ((e000) this.receiver).c.l.e;
                ((e6x) sb60Var.c).m(null, "");
                ((e6x) sb60Var.e).l(((g1s) sb60Var.d).b.getValue());
                return Unit.a;
            case 17:
                ist istVar = ((e000) this.receiver).c.l;
                istVar.B6();
                sb60 sb60Var2 = istVar.e;
                List list2 = (List) istVar.k.getValue();
                sb60Var2.getClass();
                list2.getClass();
                ((e6x) sb60Var2.g).m(null, list2);
                ((e6x) sb60Var2.e).l(((g1s) sb60Var2.d).b.getValue());
                return Unit.a;
            case 18:
                bvt bvtVar = (bvt) this.receiver;
                mj6 mj6Var = bvtVar.a;
                if (mj6Var == null) {
                    Intrinsics.l("coroutineScope");
                    throw null;
                }
                al6.Z(mj6Var, null);
                bvtVar.k();
                xut xutVar = bvtVar.e;
                if (xutVar == null) {
                    Intrinsics.l("connectionManager");
                    throw null;
                }
                xutVar.f.close();
                lsx lsxVar = xutVar.g;
                if (lsxVar != null) {
                    lsxVar.close();
                }
                return Unit.a;
            case 19:
                ((lf7) this.receiver).S5();
                return Unit.a;
            case 20:
                ((lf7) this.receiver).M();
                return Unit.a;
            case 21:
                ((lf7) this.receiver).S5();
                return Unit.a;
            case 22:
                ((lf7) this.receiver).o6();
                return Unit.a;
            case 23:
                ((lf7) this.receiver).n4();
                return Unit.a;
            case 24:
                ((lf7) this.receiver).n4();
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((lf7) this.receiver).i2();
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((lf7) this.receiver).D();
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((lf7) this.receiver).A();
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((lf7) this.receiver).Y0();
                return Unit.a;
            default:
                ((lf7) this.receiver).q4();
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pbs(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.b = b;
    }
}
