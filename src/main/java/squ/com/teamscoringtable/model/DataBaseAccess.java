package squ.com.teamscoringtable.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class DataBaseAccess {

    @Autowired
    private NamedParameterJdbcTemplate jdbc;

    public List<team> getAllTeams() {
        String query = "SELECT * FROM Teams ORDER BY TeamName";
        return jdbc.query(query, new BeanPropertyRowMapper<>(team.class));
    }

    public team getTeamById(int id) {
        String query = "SELECT * FROM Teams WHERE TeamID = :id";
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("id", id);
        List<team> list = jdbc.query(query, params, new BeanPropertyRowMapper<>(team.class));
        return list.isEmpty() ? null : list.get(0);
    }

    public List<team> searchTeams(String keyword) {
        String query = "SELECT * FROM Teams WHERE LOWER(TeamName) LIKE LOWER(:kw) OR LOWER(Continent) LIKE LOWER(:kw)";
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("kw", "%" + keyword + "%");
        return jdbc.query(query, params, new BeanPropertyRowMapper<>(team.class));
    }

    public void save(team t) {
        String query = "INSERT INTO Teams (TeamName, Continent, Won, Drawn, Lost) VALUES (:name, :continent, :won, :drawn, :lost)";
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("name", t.getTeamName());
        params.addValue("continent", t.getContinent());
        params.addValue("won", t.getWon());
        params.addValue("drawn", t.getDrawn());
        params.addValue("lost", t.getLost());
        jdbc.update(query, params);
    }

    public void delete(int id) {
        String query = "DELETE FROM Teams WHERE TeamID = :id";
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("id", id);
        jdbc.update(query, params);
    }

    public void update(team t) {
        String query = "UPDATE Teams SET TeamName=:name, Continent=:continent, Won=:won, Drawn=:drawn, Lost=:lost WHERE TeamID=:id";
        MapSqlParameterSource params = new MapSqlParameterSource();
        params.addValue("id", t.getTeamId());
        params.addValue("name", t.getTeamName());
        params.addValue("continent", t.getContinent());
        params.addValue("won", t.getWon());
        params.addValue("drawn", t.getDrawn());
        params.addValue("lost", t.getLost());
        jdbc.update(query, params);
    }
}
