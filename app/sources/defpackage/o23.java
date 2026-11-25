package defpackage;

import com.alltrails.invalid.localmunity.feed.singlepost.SingleCommunityFeedPostFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o23 implements fmj {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ylj b;

    public /* synthetic */ o23(ylj yljVar, byte b) {
        this.a = b;
        this.b = yljVar;
    }

    @Override // defpackage.fmj
    public final void onResult(Object obj) {
        byte b = this.a;
        ylj yljVar = this.b;
        elj eljVar = (elj) obj;
        switch (b) {
            case 0:
                yljVar.p(eljVar);
                lmj lmjVar = yljVar.c;
                lmjVar.setRepeatCount(-1);
                lmjVar.setRepeatMode(2);
                lmjVar.e = 2.0f;
                break;
            default:
                usu usuVar = SingleCommunityFeedPostFragment.D;
                yljVar.p(eljVar);
                lmj lmjVar2 = yljVar.c;
                lmjVar2.setRepeatCount(-1);
                lmjVar2.e = 2.0f;
                break;
        }
    }
}
