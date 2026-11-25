package defpackage;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ved implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ els c;

    public /* synthetic */ ved(els elsVar, byte b) {
        this.b = b;
        this.c = elsVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        byte b = this.b;
        els elsVar = this.c;
        switch (b) {
            case 0:
                elsVar.b = obj;
                throw new AbortFlowException(this);
            default:
                elsVar.b = obj;
                throw new AbortFlowException(this);
        }
    }
}
