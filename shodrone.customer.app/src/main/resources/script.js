function getAuthToken() {
    return sessionStorage.getItem('authToken');
}

function loadCustomerProposals() {
    const token = getAuthToken();
    if (!token) {
        alert("Please login first!");
        window.location.href = "/index.html";
        return;
    }

    fetch("/showProposals", {
        headers: {
            'Authorization': 'Bearer ' + token,
            'Content-Type': 'application/json'
        }
    })
        .then(handleResponse)
        .then(displayShowProposals)
        .catch(handleError);
}

function loadScheduledShows() {
    const token = getAuthToken();
    if (!token) {
        alert("Please login first!");
        window.location.href = "/index.html";
        return;
    }

    fetch("/scheduledShows", {
        headers: {
            'Authorization': 'Bearer ' + token,
            'Content-Type': 'application/json'
        }
    })
        .then(handleResponse)
        .then(displayScheduledShows)
        .catch(handleError);
}

function loadAllScheduledShows() {
    const token = getAuthToken();
    if (!token) {
        alert("Please login first!");
        window.location.href = "/index.html";
        return;
    }

    fetch("/allShows", {
        headers: {
            'Authorization': 'Bearer ' + token,
            'Content-Type': 'application/json'
        }
    })
        .then(handleResponse)
        .then(displayAllShows)
        .catch(handleError);
}

function handleResponse(response) {
    if (response.status === 401) {
        alert("Session expired. Please login again.");
        sessionStorage.removeItem('authToken');
        window.location.href = "/index.html";
        throw new Error("Unauthorized");
    }
    if (!response.ok) {
        throw new Error(`HTTP error! status: ${response.status}`);
    }
    return response.json();
}

function displayShowProposals(showProposals) {
    const container = document.getElementById("showProposals");
    container.innerHTML = "<h2>Show Proposal List</h2>";

    if (showProposals.length === 0) {
        container.innerHTML += "<p>No show proposals found.</p>";
        return;
    }

    container.appendChild(createProposalsTable(showProposals));
}

function displayScheduledShows(scheduledShows) {
    const container = document.getElementById("scheduledShows");
    container.innerHTML = "<h2>Scheduled Shows</h2>";

    if (scheduledShows.length === 0) {
        container.innerHTML += "<p>No scheduled Shows found.</p>";
        return;
    }
    container.appendChild(createScheduledShowsTable(scheduledShows));
}

function displayAllShows(allShows) {
    const container = document.getElementById("allShows");
    container.innerHTML = "<h2>All Shows</h2>";

    if (allShows.length === 0) {
        container.innerHTML += "<p>No Shows found.</p>";
        return;
    }
    container.appendChild(createAllShowsTable(allShows));
}

function createProposalsTable(showProposals) {
    const table = document.createElement("table");
    table.className = "proposals-table";

    // Create header
    const thead = document.createElement("thead");
    const headerRow = document.createElement("tr");
    const headers = ["ID", "Date", "Address", "Height", "Coordinates", "Duration", "Document", "Actions"];

    headers.forEach(text => {
        const th = document.createElement("th");
        th.textContent = text;
        headerRow.appendChild(th);
    });
    thead.appendChild(headerRow);
    table.appendChild(thead);

    // Create body
    const tbody = document.createElement("tbody");
    showProposals.forEach(proposal => {
        const tr = document.createElement("tr");

        // Id column
        const idTd = document.createElement("td");
        idTd.textContent = proposal.id;
        tr.appendChild(idTd);

        // Date column (combining date and time)
        const dateTd = document.createElement("td");
        const fullDate = proposal.date && proposal.time ? `${proposal.date} ${proposal.time}` : (proposal.date || proposal.time || '');
        dateTd.textContent = fullDate;
        tr.appendChild(dateTd);

        // Add data columns
        const dataColumns = [proposal.address, proposal.height + " m", proposal.coordinates, proposal.duration + " min"];
        dataColumns.forEach(text => {
            const td = document.createElement("td");
            td.textContent = text;
            tr.appendChild(td);
        });

        // Add document download column
        const documentTd = document.createElement("td");
        const downloadLink = document.createElement("a");
        downloadLink.textContent = "Download";
        downloadLink.href = "#";
        downloadLink.className = "download-link";
        downloadLink.onclick = (e) => {
            e.preventDefault();
            downloadDocument(proposal.id);
        };
        documentTd.appendChild(downloadLink);
        tr.appendChild(documentTd);

        // Add actions column
        const actionsTd = document.createElement("td");

        // Accept button
        const acceptBtn = document.createElement("button");
        acceptBtn.textContent = "Accept";
        acceptBtn.className = "action-button accept-button";
        acceptBtn.onclick = () => handleProposalAction(proposal.id, 'accept');

        // Reject button
        const rejectBtn = document.createElement("button");
        rejectBtn.textContent = "Reject";
        rejectBtn.className = "action-button reject-button";
        rejectBtn.onclick = () => handleProposalAction(proposal.id, 'reject');

        actionsTd.appendChild(acceptBtn);
        actionsTd.appendChild(rejectBtn);
        tr.appendChild(actionsTd);

        tbody.appendChild(tr);
    });
    table.appendChild(tbody);

    return table;
}

function createScheduledShowsTable(scheduledShows) {
    const table = document.createElement("table");
    table.className = "proposals-table";

    // Create header
    const thead = document.createElement("thead");
    const headerRow = document.createElement("tr");
    const headers = ["ID", "Date", "Address", "Height", "Coordinates", "Duration", "Document"];

    headers.forEach(text => {
        const th = document.createElement("th");
        th.textContent = text;
        headerRow.appendChild(th);
    });
    thead.appendChild(headerRow);
    table.appendChild(thead);

    // Create body
    const tbody = document.createElement("tbody");
    scheduledShows.forEach(proposal => {
        const tr = document.createElement("tr");

        // Id column
        const idTd = document.createElement("td");
        idTd.textContent = proposal.id;
        tr.appendChild(idTd);

        // Date column (combining date and time)
        const dateTd = document.createElement("td");
        const fullDate = proposal.date && proposal.time ? `${proposal.date} ${proposal.time}` : (proposal.date || proposal.time || '');
        dateTd.textContent = fullDate;
        tr.appendChild(dateTd);

        // Add data columns
        const dataColumns = [proposal.address, proposal.height + " m", proposal.coordinates, proposal.duration + " min"];
        dataColumns.forEach(text => {
            const td = document.createElement("td");
            td.textContent = text;
            tr.appendChild(td);
        });

        // Add document download column
        const documentTd = document.createElement("td");
        const downloadLink = document.createElement("a");
        downloadLink.textContent = "Download";
        downloadLink.href = "#";
        downloadLink.className = "download-link";
        downloadLink.onclick = (e) => {
            e.preventDefault();
            downloadDocument(proposal.id);
        };
        documentTd.appendChild(downloadLink);
        tr.appendChild(documentTd);

        tbody.appendChild(tr);
    });
    table.appendChild(tbody);

    return table;
}

function createAllShowsTable(allShows) {
    const table = document.createElement("table");
    table.className = "proposals-table";

    // Create header with all the new columns
    const thead = document.createElement("thead");
    const headerRow = document.createElement("tr");
    const headers = ["ID", "Date", "Address", "Height", "Coordinates",  "Duration", "Drone Qty", "Video Link", "Figures", "Drone Models", "Document"];

    headers.forEach(text => {
        const th = document.createElement("th");
        th.textContent = text;
        headerRow.appendChild(th);
    });
    thead.appendChild(headerRow);
    table.appendChild(thead);

    // Create body
    const tbody = document.createElement("tbody");
    allShows.forEach(proposal => {
        const tr = document.createElement("tr");

        // ID column
        const idTd = document.createElement("td");
        idTd.textContent = proposal.id;
        tr.appendChild(idTd);

        // Date column (combining date and time)
        const dateTd = document.createElement("td");
        const fullDate = proposal.date && proposal.time ? `${proposal.date} ${proposal.time}` : (proposal.date || proposal.time || '');
        dateTd.textContent = fullDate;
        tr.appendChild(dateTd);


        // Address column
        const addressTd = document.createElement("td");
        addressTd.textContent = proposal.address || '';
        tr.appendChild(addressTd);

        // Height column
        const heightTd = document.createElement("td");
        heightTd.textContent = proposal.height ? `${proposal.height} m` : '';
        tr.appendChild(heightTd);

        // Coordinates column
        const coordinatesTd = document.createElement("td");
        coordinatesTd.textContent = proposal.coordinates || '';
        tr.appendChild(coordinatesTd);

        // Duration column
        const durationTd = document.createElement("td");
        durationTd.textContent = proposal.duration ? `${proposal.duration} min` : '';
        tr.appendChild(durationTd);

        // Drone Quantity column
        const droneQtdTd = document.createElement("td");
        droneQtdTd.textContent = proposal.droneQtd || '';
        tr.appendChild(droneQtdTd);

        // Video Link column
        const videoTd = document.createElement("td");
        if (proposal.videoLink && proposal.videoLink.trim() !== '') {
            const videoLink = document.createElement("a");
            videoLink.href = proposal.videoLink;
            videoLink.textContent = "View Video";
            videoLink.target = "_blank";
            videoLink.className = "video-link";
            videoTd.appendChild(videoLink);
        } else {
            videoTd.textContent = "No video";
        }
        tr.appendChild(videoTd);

        // Figures column
        const figuresTd = document.createElement("td");
        figuresTd.textContent = proposal.figures || 'No figures';
        figuresTd.style.maxWidth = "200px";
        figuresTd.style.wordWrap = "break-word";
        tr.appendChild(figuresTd);

        // Drones column (drone models with quantities)
        const dronesTd = document.createElement("td");
        dronesTd.textContent = proposal.droneModels || 'No drones';
        dronesTd.style.maxWidth = "200px";
        dronesTd.style.wordWrap = "break-word";
        tr.appendChild(dronesTd);

        // Document download column
        const documentTd = document.createElement("td");
        const downloadLink = document.createElement("a");
        downloadLink.textContent = "Download";
        downloadLink.href = "#";
        downloadLink.className = "download-link";
        downloadLink.onclick = (e) => {
            e.preventDefault();
            downloadDocument(proposal.id);
        };
        documentTd.appendChild(downloadLink);
        tr.appendChild(documentTd);

        tbody.appendChild(tr);
    });
    table.appendChild(tbody);

    return table;
}

function downloadDocument(proposalId) {
    const token = getAuthToken();
    if (!token) {
        alert("Please login first!");
        window.location.href = "/index.html";
        return;
    }

    fetch(`/showProposals/${proposalId}/download`, {
        method: 'GET',
        headers: {
            'Authorization': 'Bearer ' + token
        }
    })
        .then(response => {
            if (response.status === 401) {
                alert("Session expired. Please login again.");
                sessionStorage.removeItem('authToken');
                window.location.href = "/index.html";
                throw new Error("Unauthorized");
            }
            if (response.status === 404) {
                alert("Document not found for this proposal.");
                throw new Error("Document not found");
            }
            if (!response.ok) {
                throw new Error(`HTTP error! status: ${response.status}`);
            }
            return response.blob();
        })
        .then(blob => {
            // Create download link
            const url = window.URL.createObjectURL(blob);
            const a = document.createElement('a');
            a.style.display = 'none';
            a.href = url;
            a.download = `proposal_${proposalId}_document.txt`;
            document.body.appendChild(a);
            a.click();
            window.URL.revokeObjectURL(url);
            document.body.removeChild(a);
        })
        .catch(error => {
            console.error('Error downloading document:', error);
            if (error.message !== "Unauthorized" && error.message !== "Document not found") {
                alert('Error downloading document: ' + error.message);
            }
        });
}

function handleProposalAction(proposalId, action) {
    const token = getAuthToken();
    if (!token) {
        alert("Please login first!");
        window.location.href = "/index.html";
        return;
    }

    // Confirm action
    const actionText = action === 'accept' ? 'accept' : 'reject';
    if (!confirm(`Are you sure you want to ${actionText} proposal #${proposalId}?`)) {
        return;
    }

    fetch(`/showProposals/${proposalId}/${action}`, {
        method: 'POST',
        headers: {
            'Authorization': 'Bearer ' + token,
            'Content-Type': 'application/json'
        }
    })
        .then(handleResponse)
        .then(result => {
            alert(`Proposal #${proposalId} has been ${actionText}ed successfully!`);
            // Reload proposals to reflect changes
            loadCustomerProposals();
        })
        .catch(error => {
            console.error(`Error ${actionText}ing proposal:`, error);
            if (error.message !== "Unauthorized") {
                alert(`Error ${actionText}ing proposal: ${error.message}`);
            }
        });
}

function createTable(headers, rows) {
    const table = document.createElement("table");
    table.className = "data-table";

    // Create header
    const thead = document.createElement("thead");
    const headerRow = document.createElement("tr");
    headers.forEach(text => {
        const th = document.createElement("th");
        th.textContent = text;
        headerRow.appendChild(th);
    });
    thead.appendChild(headerRow);
    table.appendChild(thead);

    // Create body
    const tbody = document.createElement("tbody");
    rows.forEach(row => {
        const tr = document.createElement("tr");
        row.forEach(text => {
            const td = document.createElement("td");
            td.textContent = text;
            tr.appendChild(td);
        });
        tbody.appendChild(tr);
    });
    table.appendChild(tbody);

    return table;
}

function handleError(error) {
    console.error("Error:", error);
    if (error.message !== "Unauthorized") {
        alert("An error occurred: " + error.message);
    }
}