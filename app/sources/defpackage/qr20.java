package defpackage;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qr20 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qr20(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i;
        byte b = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                trw trwVar = (trw) obj3;
                kmd kmdVar = (kmd) obj2;
                Function0 function0 = (Function0) obj;
                if (trwVar != null) {
                    ((ou8) trwVar).a();
                }
                kmd.a(kmdVar);
                function0.invoke();
                return Unit.a;
            default:
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj3;
                tfg tfgVar = (tfg) obj2;
                w5x w5xVar = (w5x) obj;
                int i2 = 0;
                if (snapshotStateList == null || !snapshotStateList.isEmpty()) {
                    ListIterator listIterator = snapshotStateList.listIterator();
                    i = 0;
                    while (true) {
                        uei ueiVar = (uei) listIterator;
                        if (ueiVar.hasNext()) {
                            yb1 yb1Var = (yb1) ueiVar.next();
                            if (((Boolean) ((nqw) yb1Var.c.d).getValue()).booleanValue() || ((Boolean) ((nqw) yb1Var.c.e).getValue()).booleanValue()) {
                                i++;
                                if (i < 0) {
                                    iz4.o();
                                    throw null;
                                }
                            }
                        }
                    }
                } else {
                    i = 0;
                }
                Iterator it = tfgVar.b.iterator();
                int i3 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i3 = -1;
                    } else if (!((dzc) it.next()).b()) {
                        i3++;
                    }
                }
                if (i3 >= 0) {
                    i2 = i3 <= ((Number) w5xVar.getValue()).intValue() ? i3 : i3 + i;
                }
                return Integer.valueOf(i2);
        }
    }
}
