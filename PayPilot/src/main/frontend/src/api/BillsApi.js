import axios from "axios";

const BASE_URL = "http://localhost:9000/bills"; // change if needed

export async function fetchBills(params = {}) {
  // params supports: search, category, status, from, to, sort
  const res = await axios.get(`${BASE_URL}/all`, { params: params.userId });
  return res.data;
}

export async function deleteBill(billId) {
  const res = await axios.delete(`${BASE_URL}/delete/${billId}`);
  return res.data;
}