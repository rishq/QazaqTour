package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y12 implements lzq {
    public final /* synthetic */ byte b;
    public final long c;

    public y12(s9 s9Var, byte b) {
        this.b = b;
        s9Var.getClass();
        switch (b) {
            case 1:
                this.c = ((Number) s9Var.a(new awc((byte) 11))).longValue();
                break;
            default:
                this.c = ((Number) s9Var.a(new wd1((byte) 23))).longValue();
                break;
        }
    }

    @Override // defpackage.lzq
    public final String getName() {
        switch (this.b) {
            case 0:
                return d6e.i(this.c, "area_map_download_educational_message_");
            default:
                return d6e.i(this.c, "post_nav_free_prompt_neverpost_show_again_");
        }
    }
}
