package defpackage;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m130 {
    public static final o130 a;

    static {
        o130 fb20Var;
        try {
            fb20Var = new qvy(zi3.n(WebViewProviderFactoryBoundaryInterface.class, d3j.D()), (byte) 7);
        } catch (ClassNotFoundException unused) {
            fb20Var = new fb20((byte) 7);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            i1f.q(e);
            return;
        }
        a = fb20Var;
    }
}
