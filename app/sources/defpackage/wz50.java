package defpackage;

import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wz50 extends yz50 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wz50(CharSequence charSequence, Object obj, byte b) {
        super(charSequence);
        this.g = b;
        this.h = obj;
    }

    @Override // defpackage.yz50
    public final int a(int i) {
        switch (this.g) {
            case 0:
                return i + 1;
            default:
                return ((jz50) this.h).a.end();
        }
    }

    @Override // defpackage.yz50
    public final int b(int i) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                CharSequence charSequence = this.d;
                int length = charSequence.length();
                oz50.c(i, length);
                while (i < length) {
                    if (((hz50) obj).b(charSequence.charAt(i))) {
                        return i;
                    }
                    i++;
                }
                return -1;
            default:
                Matcher matcher = ((jz50) obj).a;
                if (matcher.find(i)) {
                    return matcher.start();
                }
                return -1;
        }
    }
}
