package defpackage;

import com.alltrails.alltrails.R;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class npc extends xpc {
    public final long b;
    public final String c;
    public final String d;
    public final qyi e;
    public final b610 f;
    public final boolean g;
    public final int h;
    public final long i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final ppy n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public npc(long j, String str, String str2, qyi qyiVar, b610 b610Var, boolean z, int i, long j2) {
        super(j);
        b610Var.getClass();
        this.b = j;
        this.c = str;
        this.d = str2;
        this.e = qyiVar;
        this.f = b610Var;
        this.g = z;
        this.h = i;
        this.i = j2;
        boolean z2 = qyiVar instanceof nyi;
        this.j = doy.c(!z2);
        this.k = doy.c(z2);
        Locale locale = Locale.getDefault();
        locale.getClass();
        this.l = doy.c(!str2.equals(locale.getLanguage()));
        b610 b610Var2 = b610.DisplayOriginalText;
        this.m = b610Var == b610Var2 ? R.drawable.translation_gray_borderless : R.drawable.translation_green_borderless;
        this.n = b610Var == b610Var2 ? new ppy(R.string.see_translation) : new ppy(R.string.see_original);
    }

    public static npc a(npc npcVar, qyi qyiVar, b610 b610Var, boolean z, int i) {
        long j = npcVar.b;
        String str = npcVar.c;
        String str2 = npcVar.d;
        if ((i & 8) != 0) {
            qyiVar = npcVar.e;
        }
        qyi qyiVar2 = qyiVar;
        if ((i & 16) != 0) {
            b610Var = npcVar.f;
        }
        b610 b610Var2 = b610Var;
        if ((i & 32) != 0) {
            z = npcVar.g;
        }
        int i2 = npcVar.h;
        long j2 = npcVar.i;
        npcVar.getClass();
        b610Var2.getClass();
        return new npc(j, str, str2, qyiVar2, b610Var2, z, i2, j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof npc)) {
            return false;
        }
        npc npcVar = (npc) obj;
        return this.b == npcVar.b && this.c.equals(npcVar.c) && this.d.equals(npcVar.d) && this.e.equals(npcVar.e) && this.f == npcVar.f && this.g == npcVar.g && this.h == npcVar.h && this.i == npcVar.i;
    }

    public final int hashCode() {
        return Long.hashCode(this.i) + d6e.a(this.h, jg3.b((this.f.hashCode() + ((this.e.hashCode() + fbu.a(fbu.a(Long.hashCode(this.b) * 31, 31, this.c), 31, this.d)) * 31)) * 31, 31, this.g), 31);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.b, "ReviewTextModel(id=", ", originalText=", this.c);
        sbS.append(", originalLocale=");
        sbS.append(this.d);
        sbS.append(", translatedTextState=");
        sbS.append(this.e);
        sbS.append(", translationMode=");
        sbS.append(this.f);
        sbS.append(", moreButtonExpanded=");
        sbS.append(this.g);
        sbS.append(", reviewTextBottomSpacing=");
        sbS.append(this.h);
        sbS.append(", reviewRemoteId=");
        return d6e.r(sbS, ")", this.i);
    }
}
