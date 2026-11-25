package defpackage;

import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class axu {
    public final d5a a;
    public final String b;

    public axu(d5a d5aVar, String str) {
        this.a = d5aVar;
        this.b = str;
    }

    public final Map a() {
        ajv ajvVarA = this.a.a();
        return ajvVarA == ajv.DEFAULT ? b() : sjk.i(b(), new Pair("emb.private.send_mode", ajvVarA.name()));
    }

    public Map b() {
        return rwu.d;
    }

    public /* synthetic */ axu(d5a d5aVar) {
        this(d5aVar, "");
    }
}
