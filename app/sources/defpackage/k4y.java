package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class k4y implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ j4y c;

    public /* synthetic */ k4y(j4y j4yVar, byte b) {
        this.b = b;
        this.c = j4yVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        byte b = this.b;
        j4y j4yVar = this.c;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((nqw) j4yVar.b).setValue(bool);
                break;
            case 1:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                ((nqw) j4yVar.c).setValue(bool2);
                break;
            case 2:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                ((nqw) j4yVar.a.c).setValue(bool3);
                break;
            case 3:
                Boolean bool4 = (Boolean) obj;
                bool4.booleanValue();
                ((nqw) j4yVar.b).setValue(bool4);
                break;
            case 4:
                Boolean bool5 = (Boolean) obj;
                bool5.booleanValue();
                ((nqw) j4yVar.c).setValue(bool5);
                break;
            default:
                Boolean bool6 = (Boolean) obj;
                bool6.booleanValue();
                ((nqw) j4yVar.a.c).setValue(bool6);
                break;
        }
        return Unit.a;
    }
}
