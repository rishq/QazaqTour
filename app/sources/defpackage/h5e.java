package defpackage;

import io.reactivex.exceptions.OnErrorNotImplementedException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class h5e implements r96 {
    public final /* synthetic */ byte b;

    public /* synthetic */ h5e(byte b) {
        this.b = b;
    }

    @Override // defpackage.r96
    public final void accept(Object obj) {
        switch (this.b) {
            case 0:
                break;
            default:
                eo1.E(new OnErrorNotImplementedException((Throwable) obj));
                break;
        }
    }

    public String toString() {
        switch (this.b) {
            case 0:
                return "EmptyConsumer";
            default:
                return super.toString();
        }
    }

    private final void a(Object obj) {
    }
}
