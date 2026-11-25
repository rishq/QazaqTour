package defpackage;

import androidx.compose.runtime.b;
import ch.qos.logback.classic.Level;
import com.qazaqtour.denali.compose.dialog.ComposeHostBottomSheetDialogFragment;
import com.qazaqtour.infra.ui.compose.fragment.ComposeFragment;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.g;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zi5 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zi5(pd9 pd9Var, int i) {
        this.b = (byte) 2;
        this.c = pd9Var;
    }

    /* JADX WARN: Code duplicated, block: B:141:0x01f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x01cb A[Catch: all -> 0x01be, LOOP:3: B:68:0x0186->B:85:0x01cb, LOOP_END, TryCatch #0 {all -> 0x01be, blocks: (B:61:0x0161, B:63:0x0171, B:65:0x0177, B:68:0x0186, B:70:0x0196, B:72:0x01a2, B:74:0x01ab, B:76:0x01b4, B:81:0x01c0, B:82:0x01c3, B:85:0x01cb, B:95:0x01f0, B:86:0x01ce, B:87:0x01d4, B:89:0x01da, B:91:0x01e2, B:94:0x01ec), top: B:125:0x0161 }] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Collection collectionS0;
        byte b = this.b;
        c74 c74VarC = null;
        byte b2 = 0;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ComposeFragment composeFragment = (ComposeFragment) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    isg.c(new cor[]{p7j.a().a(composeFragment.getTelemetry()), t5j.a().a(composeFragment.getTelemetry().a())}, szr.K(-48373517, wceVar, new aj5(composeFragment, b2)), wceVar, 48);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                ComposeHostBottomSheetDialogFragment composeHostBottomSheetDialogFragment = (ComposeHostBottomSheetDialogFragment) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b39.a((k8) wceVar2.n(b39.b), false, null, szr.K(225424978, wceVar2, new bj5(composeHostBottomSheetDialogFragment, b2)), wceVar2, 3072, 6);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                ((Integer) obj2).getClass();
                oo3.e((pd9) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 3:
                m6s m6sVar = (m6s) obj3;
                Set set = (Set) obj;
                synchronized (m6sVar.c) {
                    try {
                        if (((j6s) m6sVar.u.getValue()).compareTo(j6s.Idle) >= 0) {
                            ohl ohlVar = m6sVar.h;
                            if (set instanceof luu) {
                                ohl ohlVarD = ((luu) set).d();
                                Object[] objArr = ohlVarD.b;
                                long[] jArr = ohlVarD.a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i = 0;
                                    while (true) {
                                        long j = jArr[i];
                                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i2 = 8 - ((~(i - length)) >>> 31);
                                            for (int i3 = 0; i3 < i2; i3++) {
                                                if ((255 & j) < 128) {
                                                    Object obj4 = objArr[(i << 3) + i3];
                                                    if (!(obj4 instanceof l6x) || ((l6x) obj4).c(1)) {
                                                        ohlVar.a(obj4);
                                                    }
                                                }
                                                j >>= 8;
                                            }
                                            if (i2 == 8) {
                                                if (i != length) {
                                                    i++;
                                                }
                                            }
                                        } else if (i != length) {
                                            i++;
                                        }
                                    }
                                }
                            } else {
                                for (Object obj5 : set) {
                                    if (!(obj5 instanceof l6x) || ((l6x) obj5).c(1)) {
                                        ohlVar.a(obj5);
                                    }
                                }
                            }
                            c74VarC = m6sVar.C();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                if (c74VarC != null) {
                    ect ectVar = gct.c;
                    ((d74) c74VarC).resumeWith(Unit.a);
                }
                return Unit.a;
            case 4:
                fzq fzqVar = (fzq) obj3;
                dju djuVar = (dju) obj;
                uhl uhlVar = (uhl) obj2;
                if (!(uhlVar instanceof kqw)) {
                    k530.l("If you use a custom MutableState implementation you have to write a custom Saver and pass it as a saver param to rememberSaveable()");
                    return null;
                }
                kqw kqwVar = (kqw) uhlVar;
                Object objInvoke = ((Function2) fzqVar.c).invoke(djuVar, kqwVar.getValue());
                if (objInvoke == null) {
                    return null;
                }
                oqw oqwVarB = kqwVar.b();
                oqwVarB.getClass();
                return b.d(objInvoke, oqwVarB);
            case 5:
                int iIntValue3 = ((Integer) obj).intValue();
                CoroutineContext.Element element = (CoroutineContext.Element) obj2;
                g key = element.getKey();
                CoroutineContext.Element element2 = ((xfu) obj3).i.get(key);
                if (key == hct.j) {
                    m7h m7hVar = (m7h) element2;
                    m7h parent = (m7h) element;
                    while (true) {
                        if (parent == null) {
                            parent = null;
                        } else if (parent != m7hVar && (parent instanceof fxu)) {
                            sk4 sk4Var = (sk4) rp.a.getObjectVolatile((fxu) parent, u7h.c);
                            parent = sk4Var != null ? sk4Var.getParent() : null;
                        }
                    }
                    if (parent != m7hVar) {
                        ktg.l("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of ", parent, ", expected child of ", m7hVar, ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'");
                        return null;
                    }
                    if (m7hVar != null) {
                        iIntValue3++;
                    }
                } else if (element != element2) {
                    iIntValue3 = Level.ALL_INT;
                } else {
                    iIntValue3++;
                }
                return Integer.valueOf(iIntValue3);
            case 6:
                vqw vqwVar = (vqw) obj3;
                Collection collection = (Set) obj;
                AtomicReference atomicReference = vqwVar.b;
                while (true) {
                    Object obj6 = atomicReference.get();
                    if (obj6 == null) {
                        collectionS0 = collection;
                    } else if (obj6 instanceof Set) {
                        collectionS0 = iz4.j(obj6, collection);
                    } else {
                        if (!(obj6 instanceof List)) {
                            wk5.b("Unexpected notification");
                            lr6.f();
                            return null;
                        }
                        collectionS0 = CollectionsKt.s0((Collection) obj6, a.c(collection));
                    }
                    do {
                        if (atomicReference.compareAndSet(obj6, collectionS0)) {
                            if (vqwVar.c()) {
                                vqwVar.a.invoke(new de1(vqwVar, (byte) 27));
                            }
                            return Unit.a;
                        }
                    } while (atomicReference.get() == obj6);
                }
                break;
            case 7:
                return new mug(((long) ((ia3) ((yy) obj3)).a(0, (int) (((uug) obj).a >> 32), (huh) obj2)) << 32);
            case 8:
                return new mug(((long) ((ja3) obj3).a(0, (int) (((uug) obj).a & 4294967295L))) & 4294967295L);
            default:
                return new mug(((zy) obj3).a(0L, ((uug) obj).a, (huh) obj2));
        }
    }

    public /* synthetic */ zi5(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
