package defpackage;

import java.util.Map;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oaz implements maz {
    public final aaa a;

    static {
        new Regex("^[a-z][a-z0-9_*/-]*$");
        new Regex("^[a-z0-9][a-z0-9_*/-]*$");
    }

    public oaz(aaa aaaVar) {
        this.a = aaaVar;
    }

    @Override // defpackage.maz
    public final Map a() {
        return sjk.m(this.a);
    }
}
