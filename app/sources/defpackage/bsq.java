package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bsq extends og1 implements sr4 {
    public static final AtomicLong y = new AtomicLong(0);
    public final ArrayList w;
    public final ArrayList x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bsq(xs2 xs2Var) {
        super(xs2Var, y.incrementAndGet(), "pointAnnotation", asq.b);
        xs2Var.getClass();
        this.w = new ArrayList();
        this.x = new ArrayList();
        LinkedHashMap linkedHashMap = this.b;
        Boolean bool = Boolean.FALSE;
        linkedHashMap.put("icon-anchor", bool);
        this.b.put("icon-image", bool);
        this.b.put("icon-offset", bool);
        this.b.put("icon-rotate", bool);
        this.b.put("icon-size", bool);
        this.b.put("icon-text-fit", bool);
        this.b.put("icon-text-fit-padding", bool);
        this.b.put("symbol-sort-key", bool);
        this.b.put("text-anchor", bool);
        this.b.put("text-field", bool);
        this.b.put("text-justify", bool);
        this.b.put("text-letter-spacing", bool);
        this.b.put("text-line-height", bool);
        this.b.put("text-max-width", bool);
        this.b.put("text-offset", bool);
        this.b.put("text-radial-offset", bool);
        this.b.put("text-rotate", bool);
        this.b.put("text-size", bool);
        this.b.put("text-transform", bool);
        this.b.put("icon-color", bool);
        this.b.put("icon-emissive-strength", bool);
        this.b.put("icon-halo-blur", bool);
        this.b.put("icon-halo-color", bool);
        this.b.put("icon-halo-width", bool);
        this.b.put("icon-occlusion-opacity", bool);
        this.b.put("icon-opacity", bool);
        this.b.put("symbol-z-offset", bool);
        this.b.put("text-color", bool);
        this.b.put("text-emissive-strength", bool);
        this.b.put("text-halo-blur", bool);
        this.b.put("text-halo-color", bool);
        this.b.put("text-halo-width", bool);
        this.b.put("text-occlusion-opacity", bool);
        this.b.put("text-opacity", bool);
        this.b.put("icon-color-use-theme", bool);
        this.b.put("icon-halo-color-use-theme", bool);
        this.b.put("text-color-use-theme", bool);
        this.b.put("text-halo-color-use-theme", bool);
        Boolean bool2 = Boolean.TRUE;
        k("icon-allow-overlap", uny.e(bool2));
        k("text-allow-overlap", uny.e(bool2));
        k("icon-ignore-placement", uny.e(bool2));
        k("text-ignore-placement", uny.e(bool2));
    }

    @Override // defpackage.sr4
    public final ArrayList a() {
        return this.x;
    }

    @Override // defpackage.sr4
    public final ArrayList b() {
        return this.w;
    }

    @Override // defpackage.og1
    public final String f() {
        return "PointAnnotation";
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.og1
    public final void j(String str) {
        int iHashCode = str.hashCode();
        qrh qrhVar = this.p;
        qrh qrhVar2 = this.n;
        switch (iHashCode) {
            case -2146810373:
                if (str.equals("text-rotate")) {
                    jwo.o(e78.y("text-rotate"), (ayx) qrhVar2, "text-rotate");
                    jwo.o(e78.y("text-rotate"), (ayx) qrhVar, "text-rotate");
                    break;
                }
                break;
            case -2041493401:
                if (str.equals("icon-offset")) {
                    jwo.o(e78.y("icon-offset"), (ayx) qrhVar2, "icon-offset");
                    jwo.o(e78.y("icon-offset"), (ayx) qrhVar, "icon-offset");
                    break;
                }
                break;
            case -1946894033:
                if (str.equals("icon-rotate")) {
                    jwo.o(e78.y("icon-rotate"), (ayx) qrhVar2, "icon-rotate");
                    jwo.o(e78.y("icon-rotate"), (ayx) qrhVar, "icon-rotate");
                    break;
                }
                break;
            case -1747293499:
                if (str.equals("icon-color-use-theme")) {
                    jwo.o(e78.y("icon-color-use-theme"), (ayx) qrhVar2, "icon-color-use-theme");
                    jwo.o(e78.y("icon-color-use-theme"), (ayx) qrhVar, "icon-color-use-theme");
                    break;
                }
                break;
            case -1717422239:
                if (str.equals("text-radial-offset")) {
                    jwo.o(e78.y("text-radial-offset"), (ayx) qrhVar2, "text-radial-offset");
                    jwo.o(e78.y("text-radial-offset"), (ayx) qrhVar, "text-radial-offset");
                    break;
                }
                break;
            case -1708933018:
                if (str.equals("icon-halo-color")) {
                    jwo.o(e78.y("icon-halo-color"), (ayx) qrhVar2, "icon-halo-color");
                    jwo.o(e78.y("icon-halo-color"), (ayx) qrhVar, "icon-halo-color");
                    break;
                }
                break;
            case -1690648887:
                if (str.equals("icon-halo-width")) {
                    jwo.o(e78.y("icon-halo-width"), (ayx) qrhVar2, "icon-halo-width");
                    jwo.o(e78.y("icon-halo-width"), (ayx) qrhVar, "icon-halo-width");
                    break;
                }
                break;
            case -1628743893:
                if (str.equals("text-occlusion-opacity")) {
                    jwo.o(e78.y("text-occlusion-opacity"), (ayx) qrhVar2, "text-occlusion-opacity");
                    jwo.o(e78.y("text-occlusion-opacity"), (ayx) qrhVar, "text-occlusion-opacity");
                    break;
                }
                break;
            case -1600683761:
                if (str.equals("icon-color")) {
                    jwo.o(e78.y("icon-color"), (ayx) qrhVar2, "icon-color");
                    jwo.o(e78.y("icon-color"), (ayx) qrhVar, "icon-color");
                    break;
                }
                break;
            case -1595213049:
                if (str.equals("icon-image")) {
                    jwo.o(e78.y("icon-image"), (ayx) qrhVar2, "icon-image");
                    jwo.o(e78.y("icon-image"), (ayx) qrhVar, "icon-image");
                    break;
                }
                break;
            case -1436636971:
                if (str.equals("icon-size")) {
                    jwo.o(e78.y("icon-size"), (ayx) qrhVar2, "icon-size");
                    jwo.o(e78.y("icon-size"), (ayx) qrhVar, "icon-size");
                    break;
                }
                break;
            case -1362940800:
                if (str.equals("text-line-height")) {
                    jwo.o(e78.y("text-line-height"), (ayx) qrhVar2, "text-line-height");
                    jwo.o(e78.y("text-line-height"), (ayx) qrhVar, "text-line-height");
                    break;
                }
                break;
            case -1336352187:
                if (str.equals("symbol-sort-key")) {
                    jwo.o(e78.y("symbol-sort-key"), (ayx) qrhVar2, "symbol-sort-key");
                    jwo.o(e78.y("symbol-sort-key"), (ayx) qrhVar, "symbol-sort-key");
                    break;
                }
                break;
            case -1262567732:
                if (str.equals("text-transform")) {
                    jwo.o(e78.y("text-transform"), (ayx) qrhVar2, "text-transform");
                    jwo.o(e78.y("text-transform"), (ayx) qrhVar, "text-transform");
                    break;
                }
                break;
            case -1083772767:
                if (str.equals("text-size")) {
                    jwo.o(e78.y("text-size"), (ayx) qrhVar2, "text-size");
                    jwo.o(e78.y("text-size"), (ayx) qrhVar, "text-size");
                    break;
                }
                break;
            case -951348361:
                if (str.equals("icon-occlusion-opacity")) {
                    jwo.o(e78.y("icon-occlusion-opacity"), (ayx) qrhVar2, "icon-occlusion-opacity");
                    jwo.o(e78.y("icon-occlusion-opacity"), (ayx) qrhVar, "icon-occlusion-opacity");
                    break;
                }
                break;
            case -888013006:
                if (str.equals("text-halo-color")) {
                    jwo.o(e78.y("text-halo-color"), (ayx) qrhVar2, "text-halo-color");
                    jwo.o(e78.y("text-halo-color"), (ayx) qrhVar, "text-halo-color");
                    break;
                }
                break;
            case -886443260:
                if (str.equals("icon-halo-blur")) {
                    jwo.o(e78.y("icon-halo-blur"), (ayx) qrhVar2, "icon-halo-blur");
                    jwo.o(e78.y("icon-halo-blur"), (ayx) qrhVar, "icon-halo-blur");
                    break;
                }
                break;
            case -869728875:
                if (str.equals("text-halo-width")) {
                    jwo.o(e78.y("text-halo-width"), (ayx) qrhVar2, "text-halo-width");
                    jwo.o(e78.y("text-halo-width"), (ayx) qrhVar, "text-halo-width");
                    break;
                }
                break;
            case -564393509:
                if (str.equals("symbol-z-offset")) {
                    jwo.o(e78.y("symbol-z-offset"), (ayx) qrhVar2, "symbol-z-offset");
                    jwo.o(e78.y("symbol-z-offset"), (ayx) qrhVar, "symbol-z-offset");
                    break;
                }
                break;
            case -483024021:
                if (str.equals("text-opacity")) {
                    jwo.o(e78.y("text-opacity"), (ayx) qrhVar2, "text-opacity");
                    jwo.o(e78.y("text-opacity"), (ayx) qrhVar, "text-opacity");
                    break;
                }
                break;
            case -465299984:
                if (str.equals("text-justify")) {
                    jwo.o(e78.y("text-justify"), (ayx) qrhVar2, "text-justify");
                    jwo.o(e78.y("text-justify"), (ayx) qrhVar, "text-justify");
                    break;
                }
                break;
            case -199448228:
                if (str.equals("icon-halo-color-use-theme")) {
                    jwo.o(e78.y("icon-halo-color-use-theme"), (ayx) qrhVar2, "icon-halo-color-use-theme");
                    jwo.o(e78.y("icon-halo-color-use-theme"), (ayx) qrhVar, "icon-halo-color-use-theme");
                    break;
                }
                break;
            case -197162119:
                if (str.equals("text-color-use-theme")) {
                    jwo.o(e78.y("text-color-use-theme"), (ayx) qrhVar2, "text-color-use-theme");
                    jwo.o(e78.y("text-color-use-theme"), (ayx) qrhVar, "text-color-use-theme");
                    break;
                }
                break;
            case 317300605:
                if (str.equals("text-max-width")) {
                    jwo.o(e78.y("text-max-width"), (ayx) qrhVar2, "text-max-width");
                    jwo.o(e78.y("text-max-width"), (ayx) qrhVar, "text-max-width");
                    break;
                }
                break;
            case 428355132:
                if (str.equals("text-letter-spacing")) {
                    jwo.o(e78.y("text-letter-spacing"), (ayx) qrhVar2, "text-letter-spacing");
                    jwo.o(e78.y("text-letter-spacing"), (ayx) qrhVar, "text-letter-spacing");
                    break;
                }
                break;
            case 525511352:
                if (str.equals("text-halo-blur")) {
                    jwo.o(e78.y("text-halo-blur"), (ayx) qrhVar2, "text-halo-blur");
                    jwo.o(e78.y("text-halo-blur"), (ayx) qrhVar, "text-halo-blur");
                    break;
                }
                break;
            case 676079173:
                if (str.equals("icon-text-fit")) {
                    jwo.o(e78.y("icon-text-fit"), (ayx) qrhVar2, "icon-text-fit");
                    jwo.o(e78.y("icon-text-fit"), (ayx) qrhVar, "icon-text-fit");
                    break;
                }
                break;
            case 748171971:
                if (str.equals("text-color")) {
                    jwo.o(e78.y("text-color"), (ayx) qrhVar2, "text-color");
                    jwo.o(e78.y("text-color"), (ayx) qrhVar, "text-color");
                    break;
                }
                break;
            case 750756954:
                if (str.equals("text-field")) {
                    ((ayx) qrhVar2).n(e78.y("text-field"));
                    ((ayx) qrhVar).n(e78.y("text-field"));
                    break;
                }
                break;
            case 961593943:
                if (str.equals("text-emissive-strength")) {
                    jwo.o(e78.y("text-emissive-strength"), (ayx) qrhVar2, "text-emissive-strength");
                    jwo.o(e78.y("text-emissive-strength"), (ayx) qrhVar, "text-emissive-strength");
                    break;
                }
                break;
            case 1304244361:
                if (str.equals("icon-text-fit-padding")) {
                    jwo.o(e78.y("icon-text-fit-padding"), (ayx) qrhVar2, "icon-text-fit-padding");
                    jwo.o(e78.y("icon-text-fit-padding"), (ayx) qrhVar, "icon-text-fit-padding");
                    break;
                }
                break;
            case 1419415223:
                if (str.equals("icon-opacity")) {
                    jwo.o(e78.y("icon-opacity"), (ayx) qrhVar2, "icon-opacity");
                    jwo.o(e78.y("icon-opacity"), (ayx) qrhVar, "icon-opacity");
                    break;
                }
                break;
            case 1561581864:
                if (str.equals("text-halo-color-use-theme")) {
                    jwo.o(e78.y("text-halo-color-use-theme"), (ayx) qrhVar2, "text-halo-color-use-theme");
                    jwo.o(e78.y("text-halo-color-use-theme"), (ayx) qrhVar, "text-halo-color-use-theme");
                    break;
                }
                break;
            case 1638989475:
                if (str.equals("icon-emissive-strength")) {
                    jwo.o(e78.y("icon-emissive-strength"), (ayx) qrhVar2, "icon-emissive-strength");
                    jwo.o(e78.y("icon-emissive-strength"), (ayx) qrhVar, "icon-emissive-strength");
                    break;
                }
                break;
            case 1660037973:
                if (str.equals("text-anchor")) {
                    jwo.o(e78.y("text-anchor"), (ayx) qrhVar2, "text-anchor");
                    jwo.o(e78.y("text-anchor"), (ayx) qrhVar, "text-anchor");
                    break;
                }
                break;
            case 1859954313:
                if (str.equals("icon-anchor")) {
                    jwo.o(e78.y("icon-anchor"), (ayx) qrhVar2, "icon-anchor");
                    jwo.o(e78.y("icon-anchor"), (ayx) qrhVar, "icon-anchor");
                    break;
                }
                break;
            case 2053557555:
                if (str.equals("text-offset")) {
                    jwo.o(e78.y("text-offset"), (ayx) qrhVar2, "text-offset");
                    jwo.o(e78.y("text-offset"), (ayx) qrhVar, "text-offset");
                    break;
                }
                break;
        }
    }
}
