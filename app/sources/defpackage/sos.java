package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sos extends vs5 {
    public final /* synthetic */ byte b;

    public /* synthetic */ sos(byte b) {
        this.b = b;
    }

    @Override // defpackage.vs5
    public String c(Method method, int i) {
        switch (this.b) {
            case 1:
                Parameter parameter = method.getParameters()[i];
                if (!parameter.isNamePresent()) {
                    return super.c(method, i);
                }
                return "parameter '" + parameter.getName() + CoreConstants.SINGLE_QUOTE_CHAR;
            default:
                return super.c(method, i);
        }
    }

    @Override // defpackage.vs5
    public final Object e(Class cls, Object obj, Method method, Object[] objArr) {
        switch (this.b) {
            case 0:
                break;
        }
        return cd2.F(cls, obj, method, objArr);
    }

    @Override // defpackage.vs5
    public final boolean f(Method method) {
        switch (this.b) {
            case 0:
                break;
        }
        return method.isDefault();
    }
}
