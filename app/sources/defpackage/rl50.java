package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rl50 implements nm50 {
    public final /* synthetic */ byte a;
    public final Boolean b;

    public /* synthetic */ rl50(Boolean bool, byte b) {
        this.a = b;
        this.b = bool;
    }

    @Override // defpackage.nm50
    public final /* synthetic */ void a(Object obj) {
        byte b = this.a;
    }

    @Override // defpackage.nm50
    public final /* bridge */ /* synthetic */ void c(Object obj) {
        byte b = this.a;
        Boolean bool = this.b;
        switch (b) {
            case 0:
                k050 k050Var = (k050) obj;
                if (bool != null) {
                    k050Var.a.putBoolean("hw_accel", bool.booleanValue());
                }
                break;
            default:
                Bundle bundle = ((k050) obj).a;
                if (bool == null) {
                    bundle.putInt("lft", -1);
                } else if (!bool.booleanValue()) {
                    bundle.putInt("lft", 0);
                } else {
                    bundle.putInt("lft", 1);
                }
                break;
        }
    }

    private final /* synthetic */ void b(Object obj) {
    }

    private final /* synthetic */ void d(Object obj) {
    }
}
