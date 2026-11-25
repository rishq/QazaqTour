package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gsx extends MenuInflater {
    public static final Class[] e;
    public static final Class[] f;
    public final Object[] a;
    public final Object[] b;
    public final Context c;
    public Object d;

    static {
        Class[] clsArr = {Context.class};
        e = clsArr;
        f = clsArr;
    }

    public gsx(Context context) {
        super(context);
        this.c = context;
        Object[] objArr = {context};
        this.a = objArr;
        this.b = objArr;
    }

    public static Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    public final void b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i;
        ColorStateList colorStateList;
        int resourceId;
        fsx fsxVar = new fsx(this, menu);
        int eventType = xmlPullParser.getEventType();
        do {
            i = 2;
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                    break;
                } else {
                    k530.m("Expecting menu, got ".concat(name));
                    return;
                }
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z = false;
        boolean z2 = false;
        String str = null;
        while (!z) {
            if (eventType == 1) {
                k530.m("Unexpected end of document");
                return;
            }
            Menu menu2 = fsxVar.a;
            if (eventType == i) {
                if (!z2) {
                    String name2 = xmlPullParser.getName();
                    boolean zEquals = name2.equals("group");
                    Context context = this.c;
                    if (zEquals) {
                        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, kwr.p);
                        fsxVar.b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                        fsxVar.c = typedArrayObtainStyledAttributes.getInt(3, 0);
                        fsxVar.d = typedArrayObtainStyledAttributes.getInt(4, 0);
                        fsxVar.e = typedArrayObtainStyledAttributes.getInt(5, 0);
                        fsxVar.f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                        fsxVar.g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                    } else if (name2.equals("item")) {
                        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, kwr.q);
                        fsxVar.i = typedArrayObtainStyledAttributes2.getResourceId(2, 0);
                        fsxVar.j = (typedArrayObtainStyledAttributes2.getInt(5, fsxVar.c) & (-65536)) | (typedArrayObtainStyledAttributes2.getInt(6, fsxVar.d) & 65535);
                        fsxVar.k = typedArrayObtainStyledAttributes2.getText(7);
                        fsxVar.l = typedArrayObtainStyledAttributes2.getText(8);
                        fsxVar.m = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
                        String string = typedArrayObtainStyledAttributes2.getString(9);
                        fsxVar.n = string == null ? (char) 0 : string.charAt(0);
                        fsxVar.o = typedArrayObtainStyledAttributes2.getInt(16, 4096);
                        String string2 = typedArrayObtainStyledAttributes2.getString(10);
                        fsxVar.p = string2 == null ? (char) 0 : string2.charAt(0);
                        fsxVar.q = typedArrayObtainStyledAttributes2.getInt(20, 4096);
                        if (typedArrayObtainStyledAttributes2.hasValue(11)) {
                            fsxVar.r = typedArrayObtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                        } else {
                            fsxVar.r = fsxVar.e;
                        }
                        fsxVar.s = typedArrayObtainStyledAttributes2.getBoolean(3, false);
                        fsxVar.t = typedArrayObtainStyledAttributes2.getBoolean(4, fsxVar.f);
                        fsxVar.u = typedArrayObtainStyledAttributes2.getBoolean(1, fsxVar.g);
                        fsxVar.v = typedArrayObtainStyledAttributes2.getInt(21, -1);
                        fsxVar.y = typedArrayObtainStyledAttributes2.getString(12);
                        fsxVar.w = typedArrayObtainStyledAttributes2.getResourceId(13, 0);
                        fsxVar.x = typedArrayObtainStyledAttributes2.getString(15);
                        String string3 = typedArrayObtainStyledAttributes2.getString(14);
                        boolean z3 = string3 != null;
                        if (z3 && fsxVar.w == 0 && fsxVar.x == null) {
                            fsxVar.z = (sc) fsxVar.a(string3, f, this.b);
                        } else {
                            if (z3) {
                                Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                            }
                            fsxVar.z = null;
                        }
                        fsxVar.A = typedArrayObtainStyledAttributes2.getText(17);
                        fsxVar.B = typedArrayObtainStyledAttributes2.getText(22);
                        if (typedArrayObtainStyledAttributes2.hasValue(19)) {
                            fsxVar.D = ps9.c(typedArrayObtainStyledAttributes2.getInt(19, -1), fsxVar.D);
                        } else {
                            fsxVar.D = null;
                        }
                        if (typedArrayObtainStyledAttributes2.hasValue(18)) {
                            if (!typedArrayObtainStyledAttributes2.hasValue(18) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(18, 0)) == 0 || (colorStateList = szr.v(resourceId, context)) == null) {
                                colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(18);
                            }
                            fsxVar.C = colorStateList;
                        } else {
                            fsxVar.C = null;
                        }
                        typedArrayObtainStyledAttributes2.recycle();
                        fsxVar.h = false;
                        xmlPullParser = xmlPullParser;
                    } else if (name2.equals("menu")) {
                        fsxVar.h = true;
                        SubMenu subMenuAddSubMenu = menu2.addSubMenu(fsxVar.b, fsxVar.i, fsxVar.j, fsxVar.k);
                        fsxVar.b(subMenuAddSubMenu.getItem());
                        xmlPullParser = xmlPullParser;
                        b(xmlPullParser, attributeSet, subMenuAddSubMenu);
                    } else {
                        xmlPullParser = xmlPullParser;
                        str = name2;
                        z2 = true;
                    }
                }
                z = z;
            } else if (eventType != 3) {
                z = z;
            } else {
                String name3 = xmlPullParser.getName();
                if (z2 && name3.equals(str)) {
                    xmlPullParser = xmlPullParser;
                    z2 = false;
                    str = null;
                } else {
                    if (name3.equals("group")) {
                        fsxVar.b = 0;
                        fsxVar.c = 0;
                        fsxVar.d = 0;
                        fsxVar.e = 0;
                        fsxVar.f = true;
                        fsxVar.g = true;
                    } else if (name3.equals("item")) {
                        if (!fsxVar.h) {
                            sc scVar = fsxVar.z;
                            if (scVar == null || !scVar.a()) {
                                fsxVar.h = true;
                                fsxVar.b(menu2.add(fsxVar.b, fsxVar.i, fsxVar.j, fsxVar.k));
                            } else {
                                fsxVar.h = true;
                                fsxVar.b(menu2.addSubMenu(fsxVar.b, fsxVar.i, fsxVar.j, fsxVar.k).getItem());
                            }
                        }
                    } else if (name3.equals("menu")) {
                        z = true;
                    }
                    z = z;
                }
            }
            eventType = xmlPullParser.next();
            i = 2;
            z = z;
            z2 = z2;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i, Menu menu) {
        if (!(menu instanceof dzk)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z = false;
        try {
            try {
                layout = this.c.getResources().getLayout(i);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof dzk) {
                    dzk dzkVar = (dzk) menu;
                    if (!dzkVar.p) {
                        dzkVar.y();
                        z = true;
                    }
                }
                b(layout, attributeSetAsAttributeSet, menu);
                if (z) {
                    ((dzk) menu).x();
                }
                layout.close();
            } catch (IOException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            } catch (XmlPullParserException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (z) {
                ((dzk) menu).x();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
