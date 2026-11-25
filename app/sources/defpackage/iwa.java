package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class iwa extends jwa {
    public final /* synthetic */ byte a;
    public final Pattern b;

    public /* synthetic */ iwa(Pattern pattern, byte b) {
        this.a = b;
        this.b = pattern;
    }

    @Override // defpackage.jwa
    public final boolean a(d0a d0aVar, d0a d0aVar2) {
        byte b = this.a;
        Pattern pattern = this.b;
        switch (b) {
            case 0:
                return pattern.matcher(d0aVar2.J()).find();
            case 1:
                return pattern.matcher(d0aVar2.F()).find();
            case 2:
                return pattern.matcher(d0aVar2.K()).find();
            default:
                d0aVar2.getClass();
                StringBuilder sbB = hdx.b();
                swi.Q(new au6(sbB, (byte) 16), d0aVar2);
                return pattern.matcher(hdx.g(sbB)).find();
        }
    }

    public final String toString() {
        byte b = this.a;
        Pattern pattern = this.b;
        switch (b) {
            case 0:
                return ":matches(" + pattern + ")";
            case 1:
                return ":matchesOwn(" + pattern + ")";
            case 2:
                return ":matchesWholeOwnText(" + pattern + ")";
            default:
                return ":matchesWholeText(" + pattern + ")";
        }
    }
}
