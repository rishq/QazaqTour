package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Range;
import android.util.Size;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ypf {
    public static final Range e;
    public final g24 a;
    public final v2y b;
    public final v2y c;
    public final v2y d;

    static {
        Integer numValueOf = Integer.valueOf(SyslogConstants.LOG_CLOCK);
        e = new Range(numValueOf, numValueOf);
    }

    public ypf(g24 g24Var) {
        g24Var.getClass();
        this.a = g24Var;
        final byte b = 0;
        this.b = myh.b(new Function0(this) { // from class: xpf
            public final /* synthetic */ ypf c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                ypf ypfVar = this.c;
                switch (b2) {
                    case 0:
                        int[] iArr = (int[]) ypfVar.a.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
                        boolean z = false;
                        if (iArr != null) {
                            for (int i : iArr) {
                                if (i == 9) {
                                    z = true;
                                }
                            }
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        List list = (List) ypfVar.d.getValue();
                        if (list.isEmpty()) {
                            list = null;
                        }
                        if (list == null) {
                            return null;
                        }
                        Iterator it = list.iterator();
                        if (!it.hasNext()) {
                            ea20.f();
                            return null;
                        }
                        Object next = it.next();
                        if (it.hasNext()) {
                            int iA = uhw.a((Size) next);
                            do {
                                Object next2 = it.next();
                                int iA2 = uhw.a((Size) next2);
                                if (iA < iA2) {
                                    next = next2;
                                    iA = iA2;
                                }
                            } while (it.hasNext());
                        }
                        return (Size) next;
                    default:
                        Size[] highSpeedVideoSizes = ((StreamConfigurationMap) ((yuf) ypfVar.a.c().c).c).getHighSpeedVideoSizes();
                        return highSpeedVideoSizes != null ? w52.v(highSpeedVideoSizes) : y9a.b;
                }
            }
        });
        final byte b2 = 1;
        this.c = myh.b(new Function0(this) { // from class: xpf
            public final /* synthetic */ ypf c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                ypf ypfVar = this.c;
                switch (b3) {
                    case 0:
                        int[] iArr = (int[]) ypfVar.a.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
                        boolean z = false;
                        if (iArr != null) {
                            for (int i : iArr) {
                                if (i == 9) {
                                    z = true;
                                }
                            }
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        List list = (List) ypfVar.d.getValue();
                        if (list.isEmpty()) {
                            list = null;
                        }
                        if (list == null) {
                            return null;
                        }
                        Iterator it = list.iterator();
                        if (!it.hasNext()) {
                            ea20.f();
                            return null;
                        }
                        Object next = it.next();
                        if (it.hasNext()) {
                            int iA = uhw.a((Size) next);
                            do {
                                Object next2 = it.next();
                                int iA2 = uhw.a((Size) next2);
                                if (iA < iA2) {
                                    next = next2;
                                    iA = iA2;
                                }
                            } while (it.hasNext());
                        }
                        return (Size) next;
                    default:
                        Size[] highSpeedVideoSizes = ((StreamConfigurationMap) ((yuf) ypfVar.a.c().c).c).getHighSpeedVideoSizes();
                        return highSpeedVideoSizes != null ? w52.v(highSpeedVideoSizes) : y9a.b;
                }
            }
        });
        final byte b3 = 2;
        this.d = myh.b(new Function0(this) { // from class: xpf
            public final /* synthetic */ ypf c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                ypf ypfVar = this.c;
                switch (b4) {
                    case 0:
                        int[] iArr = (int[]) ypfVar.a.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
                        boolean z = false;
                        if (iArr != null) {
                            for (int i : iArr) {
                                if (i == 9) {
                                    z = true;
                                }
                            }
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        List list = (List) ypfVar.d.getValue();
                        if (list.isEmpty()) {
                            list = null;
                        }
                        if (list == null) {
                            return null;
                        }
                        Iterator it = list.iterator();
                        if (!it.hasNext()) {
                            ea20.f();
                            return null;
                        }
                        Object next = it.next();
                        if (it.hasNext()) {
                            int iA = uhw.a((Size) next);
                            do {
                                Object next2 = it.next();
                                int iA2 = uhw.a((Size) next2);
                                if (iA < iA2) {
                                    next = next2;
                                    iA = iA2;
                                }
                            } while (it.hasNext());
                        }
                        return (Size) next;
                    default:
                        Size[] highSpeedVideoSizes = ((StreamConfigurationMap) ((yuf) ypfVar.a.c().c).c).getHighSpeedVideoSizes();
                        return highSpeedVideoSizes != null ? w52.v(highSpeedVideoSizes) : y9a.b;
                }
            }
        });
    }

    public static List a(List list) {
        if (list.isEmpty()) {
            return y9a.b;
        }
        ArrayList arrayListO0 = CollectionsKt.O0((Collection) CollectionsKt.U(list));
        Iterator it = CollectionsKt.Q(1, list).iterator();
        while (it.hasNext()) {
            arrayListO0.retainAll((List) it.next());
        }
        return arrayListO0;
    }

    public final Range[] b(List list) {
        list.getClass();
        int size = list.size();
        if (1 <= size && size < 3 && CollectionsKt.M0(CollectionsKt.P0(list)).size() == 1) {
            List listC = c((Size) list.get(0));
            if (listC.isEmpty()) {
                listC = null;
            }
            if (listC != null) {
                if (list.size() == 2) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listC) {
                        Range range = (Range) obj;
                        if (Intrinsics.f(range.getLower(), range.getUpper())) {
                            arrayList.add(obj);
                        }
                    }
                    listC = arrayList;
                }
                return (Range[]) listC.toArray(new Range[0]);
            }
        }
        return null;
    }

    public final List c(Size size) {
        Object fctVar;
        List listM0;
        try {
            ect ectVar = gct.c;
            fctVar = ((StreamConfigurationMap) ((yuf) this.a.c().c).c).getHighSpeedVideoFpsRangesFor(size);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        if (fctVar instanceof fct) {
            fctVar = null;
        }
        Range[] rangeArr = (Range[]) fctVar;
        return (rangeArr == null || (listM0 = CollectionsKt.M0(w52.v(rangeArr))) == null) ? y9a.b : listM0;
    }
}
