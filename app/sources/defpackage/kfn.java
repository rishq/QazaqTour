package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class kfn implements Serializable {
    public final String b;
    public final String c;

    public kfn(String str, String str2) {
        scj.u(str, "oauth_token can't be null");
        scj.u(str2, "oauth_token_secret can't be null");
        this.b = str;
        this.c = str2;
    }
}
