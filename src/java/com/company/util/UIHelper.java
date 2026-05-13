package com.company.util;

public class UIHelper {

    public static String pageStart(String title) {
        return "<!DOCTYPE html><html lang='en'><head><meta charset='UTF-8'>" +
            "<meta name='viewport' content='width=device-width, initial-scale=1.0'>" +
            "<title>" + title + " | InventoryApp</title>" +
            "<style>" +
            ":root{--bg:#0f172a;--card:#1e293b;--accent:#6366f1;--accent2:#22d3ee;--text:#e2e8f0;--muted:#94a3b8;--danger:#f87171;--success:#4ade80;--warn:#fbbf24;}" +
            "*{box-sizing:border-box;margin:0;padding:0;}" +
            "body{font-family:'Segoe UI',sans-serif;background:var(--bg);color:var(--text);min-height:100vh;display:flex;flex-direction:column;}" +
            ".navbar{background:var(--card);padding:14px 30px;display:flex;justify-content:space-between;align-items:center;border-bottom:1px solid #334155;}" +
            ".navbar .brand{font-size:1.3rem;font-weight:700;color:var(--accent2);letter-spacing:1px;}" +
            ".navbar a{color:var(--muted);text-decoration:none;margin-left:20px;font-size:.9rem;transition:color .2s;}" +
            ".navbar a:hover{color:var(--accent2);}" +
            ".container{max-width:960px;margin:40px auto;padding:0 20px;flex:1;width:100%;}" +
            ".card{background:var(--card);border-radius:12px;padding:30px;box-shadow:0 4px 24px rgba(0,0,0,.4);margin-bottom:24px;}" +
            "h2{font-size:1.5rem;margin-bottom:20px;color:var(--accent2);}" +
            "label{display:block;margin-bottom:6px;color:var(--muted);font-size:.9rem;}" +
            "input[type=text],input[type=password],input[type=number],input[type=date]{width:100%;padding:10px 14px;background:#0f172a;border:1px solid #334155;border-radius:8px;color:var(--text);font-size:1rem;margin-bottom:16px;outline:none;transition:border .2s;}" +
            "input:focus{border-color:var(--accent);}" +
            ".btn{display:inline-block;padding:10px 24px;border:none;border-radius:8px;cursor:pointer;font-size:1rem;font-weight:600;text-decoration:none;transition:opacity .2s;margin-right:8px;}" +
            ".btn-primary{background:var(--accent);color:#fff;}" +
            ".btn-info{background:var(--accent2);color:#0f172a;}" +
            ".btn-danger{background:var(--danger);color:#fff;}" +
            ".btn:hover{opacity:.85;}" +
            "table{width:100%;border-collapse:collapse;}" +
            "th{background:#0f172a;color:var(--accent2);padding:12px;text-align:left;font-size:.85rem;text-transform:uppercase;letter-spacing:.5px;}" +
            "td{padding:12px;border-bottom:1px solid #334155;color:var(--text);font-size:.95rem;}" +
            "tr:hover td{background:#1a2744;}" +
            ".badge{display:inline-block;padding:3px 10px;border-radius:20px;font-size:.78rem;font-weight:600;}" +
            ".badge-warn{background:#451a03;color:var(--warn);}" +
            ".badge-ok{background:#052e16;color:var(--success);}" +
            ".badge-role{background:#1e1b4b;color:var(--accent);}" +
            ".msg-success{color:var(--success);font-weight:600;margin-bottom:12px;}" +
            ".msg-error{color:var(--danger);font-weight:600;margin-bottom:12px;}" +
            ".grid{display:grid;grid-template-columns:repeat(auto-fit,minmax(200px,1fr));gap:16px;margin-bottom:24px;}" +
            ".dash-btn{display:block;padding:18px 24px;background:#0f172a;border:1px solid #334155;border-radius:10px;color:var(--text);text-decoration:none;font-size:1rem;font-weight:600;transition:border-color .2s,background .2s;}" +
            ".dash-btn:hover{border-color:var(--accent2);background:#1a2744;}" +
            ".dash-btn span{display:block;font-size:1.8rem;margin-bottom:8px;}" +
            ".footer{text-align:center;padding:16px;color:var(--muted);font-size:.8rem;border-top:1px solid #1e293b;margin-top:auto;}" +
            "</style></head><body>";
    }

    public static String navbar(String username, String role) {
        return "<div class='navbar'>" +
            "<span class='brand'>&#128230; InventoryApp</span>" +
            "<div>" +
            "<span style='color:var(--muted);font-size:.9rem;'>&#128100; " + username +
            " <span class='badge badge-role'>" + role + "</span></span>" +
            "<a href='DashboardServlet'>Dashboard</a>" +
            "<a href='LogoutServlet'>Logout</a>" +
            "</div></div>";
    }

    public static String pageEnd() {
        return "<div class='footer'>InventoryApp v2.0 &mdash; Built with Jakarta EE &amp; PostgreSQL</div>" +
               "</body></html>";
    }
}
