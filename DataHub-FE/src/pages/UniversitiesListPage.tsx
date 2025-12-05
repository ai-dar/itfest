import { Link } from "react-router-dom";

function UniversitiesListPage() {
    return (
        <div>
            <h1>Список университетов</h1>
            <p>Тут будет фильтр, поиск и список карточек университетов.</p>
            <ul>
                {/* Пример ссылок на детальные страницы */}
                <li>
                    <Link to="/universities/1">Университет #1</Link>
                </li>
                <li>
                    <Link to="/universities/2">Университет #2</Link>
                </li>
            </ul>
        </div>
    );
}

export default UniversitiesListPage;
