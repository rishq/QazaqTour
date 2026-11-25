package defpackage;

import android.view.Surface;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface lcg {
    void close();

    int d();

    icg e();

    int g();

    Surface getSurface();

    int getWidth();

    void h();

    int j();

    void o(kcg kcgVar, Executor executor);

    icg q();
}
