package defpackage;

import android.os.Bundle;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class t150 extends x0 implements xe40 {
    public final Bundle d;

    public t150(Set set) {
        super(set);
        this.d = new Bundle();
    }

    @Override // defpackage.xe40
    public final synchronized void E0(Bundle bundle, String str) {
        this.d.putAll(bundle);
        R1(new kmu((byte) 20));
    }
}
