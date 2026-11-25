package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b0s {
    public final zzr a;
    public final hpr b = new hpr();

    public b0s(zzr zzrVar) {
        this.a = zzrVar;
    }

    public final gfw a(String str) {
        str.getClass();
        y.a("ReactionsWorker", "Getting connections for reactions list at url: ".concat(str));
        ddw<yzr> reactionsByUrl = this.a.getReactionsByUrl(str);
        wco wcoVar = new wco(new jtr((byte) 6), (byte) 17);
        reactionsByUrl.getClass();
        return new bfw(reactionsByUrl, wcoVar, (byte) 1).l(tvu.a);
    }
}
