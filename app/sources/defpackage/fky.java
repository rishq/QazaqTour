package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fky extends e3o {
    public final /* synthetic */ byte y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fky(byte b) {
        super((byte) 27);
        this.y = b;
    }

    @Override // defpackage.e3o
    public final int s(char c, StringBuilder sb) {
        switch (this.y) {
            case 0:
                if (c == ' ') {
                    sb.append((char) 3);
                } else if (c >= '0' && c <= '9') {
                    sb.append((char) (c - ','));
                } else {
                    if (c < 'a' || c > 'z') {
                        if (c < ' ') {
                            sb.append((char) 0);
                            sb.append(c);
                            return 2;
                        }
                        if (c >= '!' && c <= '/') {
                            sb.append((char) 1);
                            sb.append((char) (c - '!'));
                            return 2;
                        }
                        if (c >= ':' && c <= '@') {
                            sb.append((char) 1);
                            sb.append((char) (c - '+'));
                            return 2;
                        }
                        if (c >= '[' && c <= '_') {
                            sb.append((char) 1);
                            sb.append((char) (c - 'E'));
                            return 2;
                        }
                        if (c == '`') {
                            sb.append((char) 2);
                            sb.append((char) (c - '`'));
                            return 2;
                        }
                        if (c >= 'A' && c <= 'Z') {
                            sb.append((char) 2);
                            sb.append((char) (c - '@'));
                            return 2;
                        }
                        if (c < '{' || c > 127) {
                            sb.append("\u0001\u001e");
                            return 2 + s((char) (c - 128), sb);
                        }
                        sb.append((char) 2);
                        sb.append((char) (c - '`'));
                        return 2;
                    }
                    sb.append((char) (c - 'S'));
                }
                return 1;
            default:
                if (c == '\r') {
                    sb.append((char) 0);
                } else if (c == ' ') {
                    sb.append((char) 3);
                } else if (c == '*') {
                    sb.append((char) 1);
                } else if (c == '>') {
                    sb.append((char) 2);
                } else if (c >= '0' && c <= '9') {
                    sb.append((char) (c - ','));
                } else {
                    if (c < 'A' || c > 'Z') {
                        u8o.F(c);
                        throw null;
                    }
                    sb.append((char) (c - '3'));
                }
                return 1;
        }
    }

    @Override // defpackage.e3o
    public final int u() {
        switch (this.y) {
            case 0:
                return 2;
            default:
                return 3;
        }
    }

    @Override // defpackage.e3o, defpackage.saa
    public void x(waa waaVar) {
        switch (this.y) {
            case 1:
                StringBuilder sb = new StringBuilder();
                while (waaVar.b()) {
                    char cA = waaVar.a();
                    waaVar.d++;
                    s(cA, sb);
                    if (sb.length() % 3 == 0) {
                        e3o.K(waaVar, sb);
                        if (u8o.K(waaVar.d, 3, waaVar.a) != 3) {
                            waaVar.e = 0;
                            z(waaVar, sb);
                            break;
                        }
                    }
                }
                z(waaVar, sb);
                break;
            default:
                super.x(waaVar);
                break;
        }
    }

    @Override // defpackage.e3o
    public void z(waa waaVar, StringBuilder sb) {
        switch (this.y) {
            case 1:
                StringBuilder sb2 = waaVar.c;
                waaVar.c(sb2.length());
                int length = waaVar.f.b - sb2.length();
                waaVar.d -= sb.length();
                String str = waaVar.a;
                if ((str.length() - waaVar.g) - waaVar.d > 1 || length > 1 || (str.length() - waaVar.g) - waaVar.d != length) {
                    waaVar.d((char) 254);
                }
                if (waaVar.e < 0) {
                    waaVar.e = 0;
                }
                break;
            default:
                super.z(waaVar, sb);
                break;
        }
    }
}
