package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import com.alltrails.alltrails.R;
import com.google.android.material.badge.BadgeState$State;
import java.io.IOException;
import java.util.Locale;
import java.util.Random;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nz2 {
    public final float a;
    public float b;
    public float c;
    public final Object d;
    public final Object e;

    public nz2(Context context, BadgeState$State badgeState$State) {
        AttributeSet attributeSetAsAttributeSet;
        int styleAttribute;
        int next;
        this.e = new BadgeState$State();
        badgeState$State = badgeState$State == null ? new BadgeState$State() : badgeState$State;
        int i = badgeState$State.b;
        if (i != 0) {
            try {
                XmlResourceParser xml = context.getResources().getXml(i);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (!TextUtils.equals(xml.getName(), "badge")) {
                    throw new XmlPullParserException("Must have a <" + ((Object) "badge") + "> start tag");
                }
                attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                styleAttribute = attributeSetAsAttributeSet.getStyleAttribute();
            } catch (IOException | XmlPullParserException e) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i));
                notFoundException.initCause(e);
                throw notFoundException;
            }
        } else {
            attributeSetAsAttributeSet = null;
            styleAttribute = 0;
        }
        TypedArray typedArrayO = isg.O(context, attributeSetAsAttributeSet, uvr.c, R.attr.badgeStyle, styleAttribute == 0 ? R.style.Widget_MaterialComponents_Badge : styleAttribute, new int[0]);
        Resources resources = context.getResources();
        this.a = typedArrayO.getDimensionPixelSize(2, resources.getDimensionPixelSize(R.dimen.mtrl_badge_radius));
        this.c = typedArrayO.getDimensionPixelSize(4, resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding));
        this.b = typedArrayO.getDimensionPixelSize(5, resources.getDimensionPixelSize(R.dimen.mtrl_badge_with_text_radius));
        BadgeState$State badgeState$State2 = (BadgeState$State) this.e;
        int i2 = badgeState$State.e;
        badgeState$State2.e = i2 == -2 ? 255 : i2;
        CharSequence charSequence = badgeState$State.i;
        badgeState$State2.i = charSequence == null ? context.getString(R.string.mtrl_badge_numberless_content_description) : charSequence;
        BadgeState$State badgeState$State3 = (BadgeState$State) this.e;
        int i3 = badgeState$State.j;
        badgeState$State3.j = i3 == 0 ? R.plurals.mtrl_badge_content_description : i3;
        int i4 = badgeState$State.k;
        badgeState$State3.k = i4 == 0 ? R.string.mtrl_exceed_max_badge_number_content_description : i4;
        Boolean bool = badgeState$State.m;
        badgeState$State3.m = Boolean.valueOf(bool == null || bool.booleanValue());
        BadgeState$State badgeState$State4 = (BadgeState$State) this.e;
        int i5 = badgeState$State.g;
        badgeState$State4.g = i5 == -2 ? typedArrayO.getInt(8, 4) : i5;
        int i6 = badgeState$State.f;
        if (i6 != -2) {
            ((BadgeState$State) this.e).f = i6;
        } else {
            boolean zHasValue = typedArrayO.hasValue(9);
            BadgeState$State badgeState$State5 = (BadgeState$State) this.e;
            if (zHasValue) {
                badgeState$State5.f = typedArrayO.getInt(9, 0);
            } else {
                badgeState$State5.f = -1;
            }
        }
        BadgeState$State badgeState$State6 = (BadgeState$State) this.e;
        Integer num = badgeState$State.c;
        badgeState$State6.c = Integer.valueOf(num == null ? j740.A(context, typedArrayO, 0).getDefaultColor() : num.intValue());
        Integer num2 = badgeState$State.d;
        if (num2 != null) {
            ((BadgeState$State) this.e).d = num2;
        } else if (typedArrayO.hasValue(3)) {
            ((BadgeState$State) this.e).d = Integer.valueOf(j740.A(context, typedArrayO, 3).getDefaultColor());
        } else {
            ((BadgeState$State) this.e).d = Integer.valueOf(new hiy(context, R.style.TextAppearance_MaterialComponents_Badge).j.getDefaultColor());
        }
        BadgeState$State badgeState$State7 = (BadgeState$State) this.e;
        Integer num3 = badgeState$State.l;
        badgeState$State7.l = Integer.valueOf(num3 == null ? typedArrayO.getInt(1, 8388661) : num3.intValue());
        BadgeState$State badgeState$State8 = (BadgeState$State) this.e;
        Integer num4 = badgeState$State.n;
        badgeState$State8.n = Integer.valueOf(num4 == null ? typedArrayO.getDimensionPixelOffset(6, 0) : num4.intValue());
        ((BadgeState$State) this.e).o = Integer.valueOf(badgeState$State.n == null ? typedArrayO.getDimensionPixelOffset(10, 0) : badgeState$State.o.intValue());
        BadgeState$State badgeState$State9 = (BadgeState$State) this.e;
        Integer num5 = badgeState$State.p;
        badgeState$State9.p = Integer.valueOf(num5 == null ? typedArrayO.getDimensionPixelOffset(7, badgeState$State9.n.intValue()) : num5.intValue());
        BadgeState$State badgeState$State10 = (BadgeState$State) this.e;
        Integer num6 = badgeState$State.q;
        badgeState$State10.q = Integer.valueOf(num6 == null ? typedArrayO.getDimensionPixelOffset(11, badgeState$State10.o.intValue()) : num6.intValue());
        BadgeState$State badgeState$State11 = (BadgeState$State) this.e;
        Integer num7 = badgeState$State.r;
        badgeState$State11.r = Integer.valueOf(num7 == null ? 0 : num7.intValue());
        BadgeState$State badgeState$State12 = (BadgeState$State) this.e;
        Integer num8 = badgeState$State.s;
        badgeState$State12.s = Integer.valueOf(num8 != null ? num8.intValue() : 0);
        typedArrayO.recycle();
        Locale locale = badgeState$State.h;
        BadgeState$State badgeState$State13 = (BadgeState$State) this.e;
        if (locale == null) {
            badgeState$State13.h = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            badgeState$State13.h = locale;
        }
        this.d = badgeState$State;
    }

    public int a() {
        return ((BadgeState$State) this.e).r.intValue();
    }

    public int b() {
        return ((BadgeState$State) this.e).s.intValue();
    }

    public int c() {
        return ((BadgeState$State) this.e).e;
    }

    public int d() {
        return ((BadgeState$State) this.e).c.intValue();
    }

    public int e() {
        return ((BadgeState$State) this.e).l.intValue();
    }

    public int f() {
        return ((BadgeState$State) this.e).d.intValue();
    }

    public int g() {
        return ((BadgeState$State) this.e).k;
    }

    public CharSequence h() {
        return ((BadgeState$State) this.e).i;
    }

    public int i() {
        return ((BadgeState$State) this.e).j;
    }

    public int j() {
        return ((BadgeState$State) this.e).p.intValue();
    }

    public int k() {
        return ((BadgeState$State) this.e).n.intValue();
    }

    public int l() {
        return ((BadgeState$State) this.e).g;
    }

    public int m() {
        return ((BadgeState$State) this.e).f;
    }

    public Locale n() {
        return ((BadgeState$State) this.e).h;
    }

    public int o() {
        return ((BadgeState$State) this.e).q.intValue();
    }

    public int p() {
        return ((BadgeState$State) this.e).o.intValue();
    }

    public boolean q() {
        return ((BadgeState$State) this.e).f != -1;
    }

    public boolean r() {
        return ((BadgeState$State) this.e).m.booleanValue();
    }

    public float s(hwt hwtVar) {
        return (((((Random) this.e).nextFloat() * 2.0f) - 1.0f) * 0.5f) + 1.0f;
    }

    public void t(int i) {
        ((BadgeState$State) this.d).e = i;
        ((BadgeState$State) this.e).e = i;
    }

    public nz2(m8a m8aVar, float f) {
        Random random = new Random();
        this.d = m8aVar;
        this.a = f;
        this.e = random;
    }
}
