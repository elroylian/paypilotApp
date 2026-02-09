import React, { useEffect, useMemo, useState } from "react";
import { fetchBills, deleteBill } from "../../api/BillsApi";

function formatMoney(value) {
  if (value === null || value === undefined) return "-";
  const num = Number(value);
  if (Number.isNaN(num)) return String(value);
  return num.toLocaleString(undefined, { style: "currency", currency: "SGD" });
}

function formatDate(iso) {
  if (!iso) return "-";
  // works for "YYYY-MM-DD" coming from Spring (LocalDate)
  return new Date(iso).toLocaleDateString();
}

function badgeColor(status) {
  switch ((status || "").toUpperCase()) {
    case "PAID":
      return "#0f766e";
    case "PARTIALLY_PAID":
      return "#b45309";
    case "OVERDUE":
      return "#b91c1c";
    case "UPCOMING":
    default:
      return "#1d4ed8";
  }
}

export default function BillsMain() {
  const [bills, setBills] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  // WillBeChanged** Current User (For Testing) will be change
  const [currentUser,setCurrentUser] = useState({ userId: "U001" })

  // Filters
  const [search, setSearch] = useState("");
  const [category, setCategory] = useState("");
  const [status, setStatus] = useState("");
  const [from, setFrom] = useState("");
  const [to, setTo] = useState("");

  const [refreshKey, setRefreshKey] = useState(0);

  const params = useMemo(() => {
    const p = {};
    if (search.trim()) p.search = search.trim();
    if (category) p.category = category;
    if (status) p.status = status;
    if (from) p.from = from;
    if (to) p.to = to;
    if (currentUser) p.userId = currentUser; // WillBeChanged** Current User (For Testing) will be change
    // optional: sorting
    p.sort = "dueDate,asc";
    return p;
  }, [search, category, status, from, to, currentUser]);

  async function loadBills() {
    setLoading(true);
    setError("");
    try {
      const data = await fetchBills(params);

      // In case backend returns {content: [...] } (Spring pageable), handle both:
      const list = Array.isArray(data) ? data : (data?.content ?? []);

      setBills(list);
    } catch (e) {
      setError(
        e?.response?.data?.message ||
          e?.message ||
          "Failed to load bills. Check backend URL and CORS."
      );
    } finally {
      setLoading(false);
    }
  }

  useEffect(() => {
    loadBills();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [refreshKey, params]);

  async function handleDelete(billId) {
    const ok = window.confirm("Delete this bill?");
    if (!ok) return;
    try {
      await deleteBill(billId);
      setRefreshKey((k) => k + 1);
    } catch (e) {
      alert(e?.response?.data?.message || e?.message || "Delete failed");
    }
  }

  function resetFilters() {
    setSearch("");
    setCategory("");
    setStatus("");
    setFrom("");
    setTo("");
  }

  const filtered = 
    bills.filter(b=>{
      const categoryOk = category === "" || category.includes(b.category);
      const statusOk = status === "" || status.includes(b.status);
      const dateOk = to === "" ? from === "" || from <= b.dueDate: from <= b.dueDate && to >= b.dueDate;
	  const searchOk = search === "" || b.billName.toLowerCase().includes(search.toLowerCase()) || b.vendorName.toLowerCase().includes(search.toLowerCase());
    return categoryOk && statusOk && dateOk && searchOk;

    })

  return (
    <div style={{ padding: 20 }}>
      <h2>All Bills</h2>

      {/* Filters */}
      <div
        style={{
          display: "grid",
          gridTemplateColumns: "2fr 1fr 1fr 1fr 1fr auto",
          gap: 10,
          alignItems: "end",
          marginBottom: 16,
        }}
      >
        <div>
          <label style={{ display: "block", fontSize: 12, color: "#555" }}>
            Search (bill/vendor)
          </label>
          <input
            value={search}
            onChange={(e) => setSearch(e.target.value)}
            placeholder="e.g., rent, electricity"
            style={{ width: "100%", padding: 8 }}
          />
        </div>

        <div>
          <label style={{ display: "block", fontSize: 12, color: "#555" }}>
            Category
          </label>
          <select
            value={category}
            onChange={(e) => setCategory(e.target.value)}
            style={{ width: "100%", padding: 8 }}
          >
            <option value="">All</option>
			<option value="DEBT_PAYMENTS">Debt</option>
            <option value="HOUSE_RENT">House Rent</option>
            <option value="GROCERIES">Groceries</option>
			<option value="INTERNET_CHARGES">Internet Charges</option>
			<option value="RETIREMENT_CHARGES">Retirement Charges</option>
            <option value="CELL_PHONE_CHARGES">Cell Phone Charges</option>
          </select>
        </div>

        <div>
          <label style={{ display: "block", fontSize: 12, color: "#555" }}>
            Status
          </label>
          <select
            value={status}
            onChange={(e) => setStatus(e.target.value)}
            style={{ width: "100%", padding: 8 }}
          >
            <option value="">All</option>
            <option value="UPCOMING">Upcoming</option>
            <option value="OVERDUE">Overdue</option>
            <option value="PARTIALLY_PAID">Partially Paid</option>
            <option value="PAID">Paid</option>
          </select>
        </div>

        <div>
          <label style={{ display: "block", fontSize: 12, color: "#555" }}>
            From (due date)
          </label>
          <input
            type="date"
            value={from}
            onChange={(e) => setFrom(e.target.value)}
            style={{ width: "100%", padding: 8 }}
          />
        </div>

        <div>
          <label style={{ display: "block", fontSize: 12, color: "#555" }}>
            To (due date)
          </label>
          <input
            type="date"
            value={to}
            onChange={(e) => setTo(e.target.value)}
            style={{ width: "100%", padding: 8 }}
          />
        </div>

        <div style={{ display: "flex", gap: 2 }}>
          <button onClick={resetFilters} style={{ padding: "8px 12px" }}>
            Reset
          </button>
        </div>
      </div>

      {/* States */}
      {loading && <p>Loading bills...</p>}
      {error && <p style={{ color: "crimson" }}>{error}</p>}

      {/* Table */}
      {!loading && !error && (
        <div style={{ overflowX: "auto" }}>
          <table style={{ width: "100%", borderCollapse: "collapse" }}>
            <thead>
              <tr style={{ background: "#f3f4f6" }}>
                <th style={th}>Bill</th>
                <th style={th}>Vendor</th>
                <th style={th}>Category</th>
                <th style={th}>Due Date</th>
				<th style={th}>Amount Due</th>
                <th style={th}>Amount Total</th>
                <th style={th}>Status</th>
                <th style={th}>Frequency</th>
                <th style={th}>Actions</th>
              </tr>
            </thead>
            <tbody>
              {filtered.length === 0 ? (
                <tr>
                  <td colSpan={8} style={{ padding: 14, textAlign: "center", color: "#666" }}>
                    No bills found.
                  </td>
                </tr>
              ) : (
                filtered.map((b) => (
                  <tr key={b.billId} style={{ borderBottom: "1px solid #e5e7eb" }}>
                    <td style={td}>{b.billName || "-"}</td>
                    <td style={td}>{b.vendorName || "-"}</td>
                    <td style={td}>{b.category || "-"}</td>
                    <td style={td}>{formatDate(b.dueDate)}</td>
					<td style={td}>{formatMoney(b.amountDue)}</td>
                    <td style={td}>{formatMoney(b.amountTotal)}</td>
                    <td style={td}>
                      <span
                        style={{
                          padding: "4px 10px",
                          borderRadius: 999,
                          background: badgeColor(b.status),
                          color: "white",
                          fontSize: 12,
                        }}
                      >
                        {(b.status || "UPCOMING").replaceAll("_", " ")}
                      </span>
                    </td>
                    <td style={td}>{b.frequency || "NONE"}</td>
                    <td style={td}>
                      <button
                        onClick={() => alert(`TODO: Snoozed bill details: ${b.billId}`)}
                        style={{ marginRight: 8 }}
                      >
                        Snooze
                      </button>
                      <button
                        onClick={() => alert(`TODO: Paid bill details: ${b.billId}`)}
                        style={{ marginRight: 8 }}
                      >
                        Paid
                      </button>
                      <button onClick={() => handleDelete(b.billId)} style={{ color: "crimson" }}>
                        Delete
                      </button>
                    </td>
                  </tr>
                ))
              )}
            </tbody>
          </table>
        </div>
      )}
    </div>
  );
}

const th = {
  textAlign: "left",
  padding: "10px 12px",
  fontSize: 13,
  color: "#111827",
  borderBottom: "1px solid #e5e7eb",
  whiteSpace: "nowrap",
};

const td = {
textAlign: "left",
  padding: "10px 12px",
  fontSize: 13,
  color: "#111827",
  whiteSpace: "nowrap",
};