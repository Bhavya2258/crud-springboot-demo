const BASE_URL = "http://localhost:8080/api/students";

const btn = document.querySelector("#Submit");
const choose = document.querySelector('select[name="options"]');
const resultEl = document.querySelector("#result");

const idInput = document.querySelector("#id");
const nameInput = document.querySelector("#name");
const emailInput = document.querySelector("#email");
const ageInput = document.querySelector("#Age");
const rollnoInput = document.querySelector("#Rollno");
const subjectInput = document.querySelector("#subject");

async function sendRequest(path, method = "GET", payload = null) {
  const options = { method, headers: {} };

  if (payload !== null) {
    options.headers["Content-Type"] = "application/json";
    options.body = JSON.stringify(payload);
  }

  const response = await fetch(`${BASE_URL}${path}`, options);

  if (!response.ok) {
  const errBody = await response.text();
  throw new Error(`HTTP ${response.status}: ${errBody || response.statusText}`);
}

  const text = await response.text();
  try {
    return JSON.parse(text);
  } catch {
    return text;
  }
}

function getStudentPayload(includeId = false) {
  const ageVal = ageInput.value.trim();
  const payload = {
    name: nameInput.value.trim(),
    email: emailInput.value.trim(),
    age: ageVal === "" ? null : Number(ageVal),
    rollno: rollnoInput.value.trim(),
    subject: subjectInput.value.trim(),
  };

  if (includeId) {
    payload.id = idInput.value.trim();
  }

  return payload;
}

function showResult(message, color = "") {
  resultEl.textContent = message;
  resultEl.style.color = color;
}

btn.addEventListener("click", async () => {
  const action = choose.value;

  if (action === "Select") {
    showResult("Please choose an action from the dropdown.", "red");
    return;
  }

  btn.disabled = true;
  showResult("Loading...", "");

  try {
    if (action === "create") {
      await sendRequest("/create", "POST", getStudentPayload(false));
      showResult("Created successfully!", "green");
    } else if (action === "get") {
      const id = idInput.value.trim();
      if (!id) {
        showResult("Please enter an ID.", "red");
        return;
      }
      const params = new URLSearchParams({ id });
      const data = await sendRequest(`/get?${params.toString()}`, "GET");
      showResult(typeof data === "string" ? data : JSON.stringify(data, null, 2));
    } else if (action === "getAll") {
      const data = await sendRequest("/getAll", "GET");
      showResult(typeof data === "string" ? data : JSON.stringify(data, null, 2));
    }  else if (action === "update") {
  const id = idInput.value.trim();
  if (!id) {
    showResult("Please enter an ID to update.", "red");
    return;
  }
  const params = new URLSearchParams({ id });
  await sendRequest(`/update?${params.toString()}`, "PUT", getStudentPayload(false));
  showResult("Updated successfully!", "green"); 
}else if (action === "delete-soft") {
      const id = idInput.value.trim();
      if (!id) {
        showResult("Please enter an ID for soft delete.", "red");
        return;
      }
      const params = new URLSearchParams({ id });
      await sendRequest(`/delete-soft?${params.toString()}`, "PATCH");
      showResult("Soft deleted successfully!", "green");
    } else if (action === "delete") {
      const id = idInput.value.trim();
      if (!id) {
        showResult("Please enter an ID to delete.", "red");
        return;
      }
      const params = new URLSearchParams({ id });
      await sendRequest(`/delete?${params.toString()}`, "DELETE");
      showResult("Deleted successfully!", "green");
    }
  } catch (err) {
    showResult("Error: " + err.message, "red");
  } finally {
    btn.disabled = false;
  }
});