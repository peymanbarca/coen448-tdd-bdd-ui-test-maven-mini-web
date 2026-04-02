document.addEventListener('DOMContentLoaded', () => {
    const searchInput = document.getElementById('search-input');
    const searchBtn = document.getElementById('search-btn');
    const projectsGrid = document.getElementById('projectsGrid');

    let debounceTimeout;

    // Initial load
    fetchProjects();

    // Search event listener (real-time)
    searchInput.addEventListener('input', (e) => {
        clearTimeout(debounceTimeout);
        const query = e.target.value.trim();
        
        debounceTimeout = setTimeout(() => {
            fetchProjects(query);
        }, 300); // 300ms debounce
    });

    // Search button listener (Listing 2 requirement)
    searchBtn.addEventListener('click', () => {
        fetchProjects(searchInput.value.trim());
    });

    /**
     * Fetches projects from the API
     * @param {string} query 
     */
    async function fetchProjects(query = '') {
        try {
            const url = query ? `/api/search?q=${encodeURIComponent(query)}` : '/api/capstones';
            const response = await fetch(url);
            
            if (!response.ok) throw new Error('Network response was not ok');
            
            const projects = await response.json();
            renderProjects(projects);
        } catch (error) {
            console.error('Error fetching projects:', error);
            projectsGrid.innerHTML = `<div class="empty-state">Unable to load data. Please try again later.</div>`;
        }
    }

    /**
     * Renders project cards to the grid
     * @param {Array} projects 
     */
    function renderProjects(projects) {
        if (!projects || projects.length === 0) {
            projectsGrid.innerHTML = `<div class="empty-state">No research metadata found matching your search.</div>`;
            return;
        }

        projectsGrid.innerHTML = '';
        
        projects.forEach(project => {
            const card = document.createElement('article');
            card.className = 'project-card';
            card.id = `project-${project.id}`;
            
            card.innerHTML = `
                <div>
                    <span class="project-tag">${project.year}</span>
                    <h2 class="project-title">${project.title}</h2>
                    <div class="project-meta">
                        <strong>Author:</strong> ${project.author}<br>
                        <strong>Supervisor:</strong> ${project.supervisor}<br>
                        <strong>Location:</strong> <span id="location-val">${project.location}</span>
                    </div>
                    <p class="project-abstract">${project.abstractText}</p>
                </div>
                <a href="${project.link}" class="project-link" target="_blank" rel="noopener noreferrer">
                    View project details ➔
                </a>
            `;
            
            projectsGrid.appendChild(card);
        });
    }
});
