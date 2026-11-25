package defpackage;

import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class msf implements osf {
    public final ctf a;

    public msf(ctf ctfVar) {
        this.a = ctfVar;
    }

    @Override // defpackage.osf
    public final ctf a() {
        return this.a;
    }

    @Override // defpackage.osf
    public final int b() {
        return R.string.hike_together_create_invite_title;
    }

    @Override // defpackage.osf
    public final int c() {
        return R.string.hike_together_create;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof msf) && this.a.equals(((msf) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Create(map=" + this.a + ")";
    }
}
