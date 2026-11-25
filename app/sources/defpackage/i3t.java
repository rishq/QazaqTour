package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class i3t {
    public final hz0 a;

    public i3t(hz0 hz0Var) {
        hz0Var.getClass();
        this.a = hz0Var;
    }

    public final void a(String str, String str2, r6q r6qVar) {
        cr0 cr0Var;
        str.getClass();
        str2.getClass();
        r6qVar.getClass();
        ar0 ar0Var = ar0.Photo;
        int i = h3t.a[r6qVar.ordinal()];
        if (i == 1) {
            cr0Var = cr0.ActivityDetails;
        } else if (i == 2) {
            cr0Var = cr0.TrailDetails;
        } else if (i == 3) {
            cr0Var = cr0.ThirdPartyProfile;
        } else {
            if (i != 4) {
                k530.a();
                return;
            }
            cr0Var = cr0.PhotoGallery;
        }
        this.a.b(new xh6(str, ar0Var, str2, cr0Var));
    }
}
