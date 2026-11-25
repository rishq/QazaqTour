package defpackage;

import android.content.Context;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s0t implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;
    public final /* synthetic */ dl d;

    public /* synthetic */ s0t(add addVar, dl dlVar, byte b) {
        this.b = b;
        this.c = addVar;
        this.d = dlVar;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0073  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        r0t r0tVar;
        x0t x0tVar;
        byte b = this.b;
        add addVar = this.c;
        dl dlVar = this.d;
        pen penVarN = null;
        switch (b) {
            case 0:
                if (continuation instanceof r0t) {
                    r0tVar = (r0t) continuation;
                    int i = r0tVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        r0tVar.i = i - Level.ALL_INT;
                    } else {
                        r0tVar = new r0t(this, continuation);
                    }
                } else {
                    r0tVar = new r0t(this, continuation);
                }
                Object obj2 = r0tVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = r0tVar.i;
                if (i2 == 0) {
                    hzg.W(obj2);
                    boolean z = ((d1t) obj).c;
                    Context context = (Context) dlVar.d;
                    String string = z ? context.getString(R.string.contact_settings_remove_synced_contacts_description) : context.getString(R.string.contact_settings_nothing_to_remove);
                    r0tVar.i = 1;
                    if (addVar.emit(string, r0tVar) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj2);
                }
                return Unit.a;
            default:
                if (continuation instanceof x0t) {
                    x0tVar = (x0t) continuation;
                    int i3 = x0tVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        x0tVar.i = i3 - Level.ALL_INT;
                    } else {
                        x0tVar = new x0t(this, continuation);
                    }
                } else {
                    x0tVar = new x0t(this, continuation);
                }
                Object obj3 = x0tVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = x0tVar.i;
                if (i4 == 0) {
                    hzg.W(obj3);
                    int i5 = j0t.a[((d1t) obj).b.ordinal()];
                    if (i5 == 1) {
                        penVarN = dlVar.n();
                    } else if (i5 == 2) {
                        penVarN = dlVar.m();
                    }
                    x0tVar.i = 1;
                    if (addVar.emit(penVarN, x0tVar) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
        }
    }
}
